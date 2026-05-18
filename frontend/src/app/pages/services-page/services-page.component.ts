import { AsyncPipe } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { catchError, of } from 'rxjs';
import { ApiService, ServiceItem } from '../../core/api.service';
import { SeoService } from '../../core/seo.service';

@Component({
  selector: 'app-services-page',
  standalone: true,
  imports: [AsyncPipe],
  templateUrl: './services-page.component.html',
  styleUrl: './services-page.component.scss',
})
export class ServicesPageComponent implements OnInit {
  readonly api = inject(ApiService);
  private readonly seo = inject(SeoService);

  services$ = this.api.services().pipe(catchError(() => of([] as ServiceItem[])));

  ngOnInit(): void {
    this.seo.setPage({
      title: 'Services',
      description: 'Consulting, platform engineering, and product delivery—scoped for serious teams.',
    });
  }
}
