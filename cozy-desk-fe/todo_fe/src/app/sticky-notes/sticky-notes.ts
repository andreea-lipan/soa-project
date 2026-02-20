import { Component, OnDestroy, OnInit, signal } from '@angular/core';
import {FormsModule} from '@angular/forms';
import { Subscription } from 'rxjs';
import { NotificationsSseService, TodoCreatedEvent, TodoRequest, TodosApiService } from '@org/shared-api';
import { AuthStore } from '@org/shared-auth';

interface Todo {
  todoId?: string;
  userId: string;
  todoText: string;
  todoCompleted: boolean;
}

@Component({
  selector: 'app-sticky-notes',
  imports: [
    FormsModule
  ],
  templateUrl: './sticky-notes.html',
  styleUrl: './sticky-notes.css',
})
export class StickyNotes implements OnInit, OnDestroy {
  todos = signal<Todo[]>([]);
  newTodo = signal<string>("");
  private sub = new Subscription();

  error = signal<string | null>(null);
  loading = signal<boolean>(false);

  constructor(
    private auth: AuthStore,
    private todosApi: TodosApiService,
    private sse: NotificationsSseService
  ) {}

  ngOnInit() {
    this.reload();

    const sseSub = this.sse.connectToTodoEvents().subscribe({
      next: (evt) => {
        const newtodo = this.mapEventTotodo(evt);
        console.log("newtodo:" + newtodo);
        this.todos.update((current) => {
          const idx = current.findIndex((o) => o.todoId === newtodo.todoId);

          // not found -> prepend
          if (idx === -1) return [newtodo, ...current];

          // found -> replace / update
          const copy = current.slice();
          copy[idx] = { ...copy[idx], ...newtodo };
          return copy;
        });
      },
      error: () => {
        console.log("Live updates disconnected");
        this.error.set('Live updates disconnected.');
      },
    });

    this.sub.add(sseSub);
  }
  reload(showSpinner = true) {
    if (showSpinner) this.loading.set(true);
    this.error.set(null);

    this.todosApi.listMyTodos().subscribe({
      next: (todos) => this.todos.set(todos),
      error: (err) => {
        this.error.set(err?.error?.message ?? 'Failed to load todos.');
        this.loading.set(false);
      },
      complete: () => this.loading.set(false),
    });
  }
  ngOnDestroy() {
    this.sub.unsubscribe();
  }

  private mapEventTotodo(evt: TodoCreatedEvent): Todo {

    return {
      todoId: evt.todoId,
      userId: evt.userId,
      todoText: evt.todoText,
      todoCompleted: evt.todoCompleted
    };
  }

  success = signal(false);

  addTodo() {
    this.success.set(false);
    this.error.set(null);

    const userId = this.auth.username;
    if (!userId) {
      this.error.set('Not logged in.');
      return;
    }

    const body: TodoRequest = {
      userId,
      todoText: this.newTodo(),
      todoCompleted: false,
    };

    this.loading.set(true);

    this.todosApi.createTodo(body).subscribe({
      next: () => {
        this.success.set(true);
        this.newTodo.set(""); //reset field
      },
      error: (err) => {
        this.error.set(err?.error?.message ?? 'Failed to create todo.');
        this.loading.set(false);
      },
      complete: () => this.loading.set(false),
    });
  }

  toggle(todo: Todo) {
    todo.todoCompleted = !todo.todoCompleted;
  }

  remove(index: number) {
    // this.todos.splice(index, 1);
  }
}
