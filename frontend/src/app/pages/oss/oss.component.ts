import { AsyncPipe } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { catchError, of } from 'rxjs';
import { ApiService, OssItem } from '../../core/api.service';
import { SeoService } from '../../core/seo.service';

@Component({
  selector: 'app-oss',
  standalone: true,
  imports: [AsyncPipe],
  templateUrl: './oss.component.html',
  styleUrl: './oss.component.scss',
})
export class OssComponent implements OnInit {
  readonly api = inject(ApiService);
  private readonly seo = inject(SeoService);

  items$ = this.api.oss().pipe(catchError(() => of([] as OssItem[])));

  ngOnInit(): void {
    this.seo.setPage({
      title: 'Open source',
      description: 'Repositories and contributions worth highlighting alongside shipped client work.',
    });
  }
}
