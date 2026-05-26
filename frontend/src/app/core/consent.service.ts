import { isPlatformBrowser } from '@angular/common';
import { inject, Injectable, PLATFORM_ID } from '@angular/core';

export const TERMS_ACCEPTANCE_KEY = 'nfolio_terms_accepted_v1';

@Injectable({ providedIn: 'root' })
export class ConsentService {
  private readonly platformId = inject(PLATFORM_ID);

  hasAcceptedTerms(): boolean {
    if (!isPlatformBrowser(this.platformId)) {
      return true;
    }
    return localStorage.getItem(TERMS_ACCEPTANCE_KEY) === 'true';
  }

  acceptTerms(): void {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.setItem(TERMS_ACCEPTANCE_KEY, 'true');
    }
  }
}
