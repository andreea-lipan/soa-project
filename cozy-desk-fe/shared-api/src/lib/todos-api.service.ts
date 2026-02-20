import { Inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_BASE_URL } from './api.config';
import { AuthStore } from '@org/shared-auth';

export interface Todo {
  todoId: string;
  userId: string;
  todoText: string;
  todoCompleted: boolean;
  timestamp: string;
}

export interface TodoRequest {
  userId: string;
  todoText: string;
  todoCompleted: boolean;
}

@Injectable({ providedIn: 'root' })
export class TodosApiService {
  constructor(
    private http: HttpClient,
    @Inject(API_BASE_URL) private baseUrl: string,
    private auth: AuthStore
  ) {}

  listMyTodos(): Observable<Todo[]> {
    const username = this.auth.username;
    if (!username) {
      return new Observable<Todo[]>((sub) => {
        sub.next([]);
        sub.complete();
      });
    }

    return this.http.get<Todo[]>(
      `${this.baseUrl}/api/processing/user/${encodeURIComponent(username)}`
    );
  }

  createTodo(body: TodoRequest): Observable<Todo> {
    return this.http.post<Todo>(`${this.baseUrl}/api/todos`, body);
  }
}
