import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface Project {
  id: string | null;
  name: string;
  slug: string;
  summary?: string | null;
  body?: string | null;
  githubRepo?: string | null;
  demoUrl?: string | null;
  featured: boolean;
  sortOrder: number;
}

export interface ServiceItem {
  id: string | null;
  name: string;
  slug: string;
  summary?: string | null;
  description?: string | null;
  sortOrder: number;
}

export interface OssItem {
  id: string | null;
  repoName: string;
  url: string;
  description?: string | null;
  sortOrder: number;
}

export interface GamifiedNode {
  id: string;
  title: string;
  subtitle?: string | null;
  xpReward: number;
  unlocked: boolean;
  children: GamifiedNode[];
}

@Injectable({ providedIn: 'root' })
export class ApiService {
  private readonly http = inject(HttpClient);
  private readonly base = environment.apiUrl;

  projects(): Observable<Project[]> {
    return this.http.get<Project[]>(`${this.base}/api/public/projects`);
  }

  project(slug: string): Observable<Project> {
    return this.http.get<Project>(`${this.base}/api/public/projects/${encodeURIComponent(slug)}`);
  }

  oss(): Observable<OssItem[]> {
    return this.http.get<OssItem[]>(`${this.base}/api/public/oss`);
  }

  services(): Observable<ServiceItem[]> {
    return this.http.get<ServiceItem[]>(`${this.base}/api/public/services`);
  }

  gamifiedExperience(): Observable<GamifiedNode[]> {
    return this.http.get<GamifiedNode[]>(`${this.base}/api/public/experience/gamified`);
  }

  githubRepos(username: string): Observable<unknown[]> {
    return this.http.get<unknown[]>(
      `${this.base}/api/public/github/${encodeURIComponent(username)}/repos`,
    );
  }

  contact(body: { name: string; email: string; message: string }): Observable<{ ok: boolean }> {
    return this.http.post<{ ok: boolean }>(`${this.base}/api/public/contact`, body);
  }

  login(body: { username: string; password: string }): Observable<{ token: string; expiresInMs: number }> {
    return this.http.post<{ token: string; expiresInMs: number }>(`${this.base}/api/auth/login`, body);
  }
}
