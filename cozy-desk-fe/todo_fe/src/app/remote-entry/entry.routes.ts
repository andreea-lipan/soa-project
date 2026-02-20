import { Route } from '@angular/router';
import { RemoteEntry } from './entry';
import { StickyNotes } from '../sticky-notes/sticky-notes';

export const remoteRoutes: Route[] = [{ path: '', component: StickyNotes }];
