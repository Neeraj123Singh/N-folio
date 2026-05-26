import { Component, inject, OnInit } from '@angular/core';
import { SeoService } from '../../core/seo.service';

@Component({
  selector: 'app-terms-page',
  standalone: true,
  templateUrl: './terms-page.component.html',
  styleUrl: './terms-page.component.scss',
})
export class TermsPageComponent implements OnInit {
  private readonly seo = inject(SeoService);

  ngOnInit(): void {
    this.seo.setPage({
      title: 'Terms and Conditions',
      description: 'Terms governing use of the N-Folio portfolio site and its public tools.',
    });
  }
}
