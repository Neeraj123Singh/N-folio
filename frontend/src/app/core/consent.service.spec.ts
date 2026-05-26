import { PLATFORM_ID } from '@angular/core';
import { TestBed } from '@angular/core/testing';
import { ConsentService, TERMS_ACCEPTANCE_KEY } from './consent.service';

describe('ConsentService', () => {
  let service: ConsentService;

  beforeEach(() => {
    localStorage.clear();
    TestBed.configureTestingModule({
      providers: [{ provide: PLATFORM_ID, useValue: 'browser' }],
    });
    service = TestBed.inject(ConsentService);
  });

  it('reports terms not accepted when storage is empty', () => {
    expect(service.hasAcceptedTerms()).toBeFalse();
  });

  it('reports terms not accepted when storage has an unexpected value', () => {
    localStorage.setItem(TERMS_ACCEPTANCE_KEY, 'yes');
    expect(service.hasAcceptedTerms()).toBeFalse();
  });

  it('persists acceptance in localStorage', () => {
    service.acceptTerms();
    expect(localStorage.getItem(TERMS_ACCEPTANCE_KEY)).toBe('true');
    expect(service.hasAcceptedTerms()).toBeTrue();
  });

  it('treats terms as accepted during SSR', () => {
    TestBed.resetTestingModule();
    TestBed.configureTestingModule({
      providers: [{ provide: PLATFORM_ID, useValue: 'server' }],
    });
    const ssrService = TestBed.inject(ConsentService);
    expect(ssrService.hasAcceptedTerms()).toBeTrue();
    ssrService.acceptTerms();
    expect(localStorage.getItem(TERMS_ACCEPTANCE_KEY)).toBeNull();
  });
});
