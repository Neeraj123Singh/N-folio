import { AsyncPipe } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { catchError, map, switchMap, of } from 'rxjs';
import { ApiService, Project } from '../../core/api.service';
import { SeoService } from '../../core/seo.service';

@Component({
  selector: 'app-project-detail',
  standalone: true,
  imports: [AsyncPipe],
  templateUrl: './project-detail.component.html',
  styleUrl: './project-detail.component.scss',
})
export class ProjectDetailComponent implements OnInit {
  private readonly route = inject(ActivatedRoute);
  private readonly api = inject(ApiService);
  private readonly seo = inject(SeoService);

  project$ = this.route.paramMap.pipe(
    map((p) => p.get('slug') ?? ''),
    switchMap((slug) =>
      slug
        ? this.api.project(slug).pipe(catchError(() => of(null as Project | null)))
        : of(null),
    ),
  );

  ngOnInit(): void {
    this.seo.setPage({
      title: 'Project',
      description: 'Deep dive into a shipped project, stack choices, and outcomes.',
    });
  }
}
