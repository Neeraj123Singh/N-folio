import { ComponentFixture, TestBed } from '@angular/core/testing';
import { SeoService } from '../../core/seo.service';
import { TermsPageComponent } from './terms-page.component';

describe('TermsPageComponent', () => {
  let fixture: ComponentFixture<TermsPageComponent>;
  let seo: jasmine.SpyObj<SeoService>;

  beforeEach(async () => {
    seo = jasmine.createSpyObj('SeoService', ['setPage']);
    await TestBed.configureTestingModule({
      imports: [TermsPageComponent],
      providers: [{ provide: SeoService, useValue: seo }],
    }).compileComponents();

    fixture = TestBed.createComponent(TermsPageComponent);
    fixture.detectChanges();
  });

  it('renders terms content', () => {
    const el = fixture.nativeElement as HTMLElement;
    expect(el.querySelector('h1')?.textContent).toContain('Terms and Conditions');
    expect(el.textContent).toContain('Acceptance');
    expect(el.textContent).toContain('Use of the site');
    expect(el.textContent).toContain('Limitation of liability');
  });

  it('sets page SEO on init', () => {
    expect(seo.setPage).toHaveBeenCalledWith({
      title: 'Terms and Conditions',
      description: 'Terms governing use of the N-Folio portfolio site and its public tools.',
    });
  });
});
