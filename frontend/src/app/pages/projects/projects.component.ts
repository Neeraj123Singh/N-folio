import { AsyncPipe } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { catchError, of } from 'rxjs';
import { ApiService, Project } from '../../core/api.service';
import { SeoService } from '../../core/seo.service';

@Component({
  selector: 'app-projects',
  standalone: true,
  imports: [RouterLink, AsyncPipe],
  templateUrl: './projects.component.html',
  styleUrl: './projects.component.scss',
})
export class ProjectsComponent implements OnInit {
  readonly api = inject(ApiService);
  private readonly seo = inject(SeoService);

  projects$ = this.api.projects().pipe(catchError(() => of([] as Project[])));

  ngOnInit(): void {
    this.seo.setPage({
      title: 'Projects',
      description: 'Selected shipped work, demos, and engineering notes with optional GitHub integration.',
    });
  }
}
