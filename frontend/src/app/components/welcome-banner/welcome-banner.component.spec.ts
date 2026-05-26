import { PLATFORM_ID } from '@angular/core';
import { ComponentFixture, TestBed } from '@angular/core/testing';
import { provideRouter } from '@angular/router';
import { ConsentService } from '../../core/consent.service';
import { WelcomeBannerComponent } from './welcome-banner.component';

describe('WelcomeBannerComponent', () => {
  let fixture: ComponentFixture<WelcomeBannerComponent>;
  let consent: ConsentService;

  beforeEach(async () => {
    localStorage.clear();
    await TestBed.configureTestingModule({
      imports: [WelcomeBannerComponent],
      providers: [provideRouter([]), { provide: PLATFORM_ID, useValue: 'browser' }],
    }).compileComponents();

    fixture = TestBed.createComponent(WelcomeBannerComponent);
    consent = TestBed.inject(ConsentService);
  });

  it('shows the banner when terms are not accepted', () => {
    fixture.detectChanges();

    const banner = fixture.nativeElement.querySelector('[data-testid="welcome-banner"]');
    expect(banner).toBeTruthy();
  });

  it('hides the banner after acceptance', () => {
    fixture.detectChanges();

    const checkbox = fixture.nativeElement.querySelector('[data-testid="terms-checkbox"]') as HTMLInputElement;
    checkbox.click();
    fixture.detectChanges();

    const button = fixture.nativeElement.querySelector('[data-testid="terms-accept"]') as HTMLButtonElement;
    button.click();
    fixture.detectChanges();

    expect(consent.hasAcceptedTerms()).toBeTrue();
    expect(fixture.nativeElement.querySelector('[data-testid="welcome-banner"]')).toBeNull();
  });

  it('does not show the banner when terms were already accepted', () => {
    consent.acceptTerms();
    fixture = TestBed.createComponent(WelcomeBannerComponent);
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('[data-testid="welcome-banner"]')).toBeNull();
  });

  it('keeps continue disabled until the checkbox is checked', () => {
    fixture.detectChanges();

    const button = fixture.nativeElement.querySelector('[data-testid="terms-accept"]') as HTMLButtonElement;
    expect(button.disabled).toBeTrue();
  });

  it('enables continue after the checkbox is checked', () => {
    fixture.detectChanges();

    const checkbox = fixture.nativeElement.querySelector('[data-testid="terms-checkbox"]') as HTMLInputElement;
    checkbox.click();
    fixture.detectChanges();

    const button = fixture.nativeElement.querySelector('[data-testid="terms-accept"]') as HTMLButtonElement;
    expect(button.disabled).toBeFalse();
  });

  it('exposes accessible dialog semantics', () => {
    fixture.detectChanges();

    const banner = fixture.nativeElement.querySelector('[data-testid="welcome-banner"]');
    expect(banner.getAttribute('role')).toBe('dialog');
    expect(banner.getAttribute('aria-modal')).toBe('true');
    expect(banner.getAttribute('aria-labelledby')).toBe('welcome-title');
  });

  it('links to the terms page', () => {
    fixture.detectChanges();

    const link = fixture.nativeElement.querySelector('[data-testid="terms-link"]') as HTMLAnchorElement;
    expect(link.getAttribute('href')).toBe('/terms');
  });

  it('does not accept terms when submit is triggered without checking the box', () => {
    fixture.detectChanges();

    fixture.componentInstance.accept();
    fixture.detectChanges();

    expect(consent.hasAcceptedTerms()).toBeFalse();
    expect(fixture.nativeElement.querySelector('[data-testid="welcome-banner"]')).toBeTruthy();
  });

  it('does not show the banner during SSR', async () => {
    TestBed.resetTestingModule();
    await TestBed.configureTestingModule({
      imports: [WelcomeBannerComponent],
      providers: [provideRouter([]), { provide: PLATFORM_ID, useValue: 'server' }],
    }).compileComponents();

    fixture = TestBed.createComponent(WelcomeBannerComponent);
    fixture.detectChanges();

    expect(fixture.nativeElement.querySelector('[data-testid="welcome-banner"]')).toBeNull();
  });
});
