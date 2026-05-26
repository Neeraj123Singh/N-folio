import { isPlatformBrowser } from '@angular/common';
import { Component, inject, PLATFORM_ID } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { ConsentService } from '../../core/consent.service';

@Component({
  selector: 'app-welcome-banner',
  standalone: true,
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './welcome-banner.component.html',
  styleUrl: './welcome-banner.component.scss',
})
export class WelcomeBannerComponent {
  private readonly consent = inject(ConsentService);
  private readonly fb = inject(FormBuilder);
  private readonly platformId = inject(PLATFORM_ID);

  visible = isPlatformBrowser(this.platformId) && !this.consent.hasAcceptedTerms();

  form = this.fb.nonNullable.group({
    accepted: [false, Validators.requiredTrue],
  });

  accept(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.consent.acceptTerms();
    this.visible = false;
  }
}
