import { PLATFORM_ID } from '@angular/core';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { ConsentService } from '../../core/consent.service';
import { SeoService } from '../../core/seo.service';
import { HomeComponent } from './home.component';

describe('HomeComponent', () => {
  let fixture: ComponentFixture<HomeComponent>;
  let seo: jasmine.SpyObj<SeoService>;
  let consent: ConsentService;

  beforeEach(async () => {
    localStorage.clear();
    seo = jasmine.createSpyObj('SeoService', ['setPage']);
    await TestBed.configureTestingModule({
      imports: [HomeComponent],
      providers: [
        provideRouter([]),
        { provide: SeoService, useValue: seo },
        { provide: PLATFORM_ID, useValue: 'browser' },
      ],
    }).compileComponents();

    fixture = TestBed.createComponent(HomeComponent);
    consent = TestBed.inject(ConsentService);
  });

  it('renders home hero content', () => {
    consent.acceptTerms();
    fixture.detectChanges();

    const el = fixture.nativeElement as HTMLElement;
    expect(el.textContent).toContain('Build in public');
  });

  it('sets page SEO on init', () => {
    fixture.detectChanges();

    expect(seo.setPage).toHaveBeenCalledWith({
      title: 'Portfolio & services',
      description:
        'Engineering partner for shipping product-grade sites: portfolio, services, OSS, tools, admin workflows, and AWS-shaped delivery.',
    });
  });

  it('shows welcome banner when terms are not accepted', () => {
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('[data-testid="welcome-banner"]')).toBeTruthy();
  });

  it('hides welcome banner when terms were already accepted', () => {
    consent.acceptTerms();
    fixture = TestBed.createComponent(HomeComponent);
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('[data-testid="welcome-banner"]')).toBeNull();
  });
});
