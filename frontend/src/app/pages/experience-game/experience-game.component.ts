import { AsyncPipe } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { catchError, of } from 'rxjs';
import { ApiService, GamifiedNode } from '../../core/api.service';
import { SeoService } from '../../core/seo.service';

@Component({
  selector: 'app-experience-game',
  standalone: true,
  imports: [AsyncPipe],
  templateUrl: './experience-game.component.html',
  styleUrl: './experience-game.component.scss',
})
export class ExperienceGameComponent implements OnInit {
  readonly api = inject(ApiService);
  private readonly seo = inject(SeoService);

  tree$ = this.api.gamifiedExperience().pipe(catchError(() => of([] as GamifiedNode[])));

  ngOnInit(): void {
    this.seo.setPage({
      title: 'Interactive experience',
      description: 'A playful, tree-shaped view of career chapters—great for narrative-driven portfolios.',
    });
  }
}
