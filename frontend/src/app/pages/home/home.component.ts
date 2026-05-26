import { Component, inject, OnInit } from '@angular/core';
import { RouterLink } from '@angular/router';
import { WelcomeBannerComponent } from '../../components/welcome-banner/welcome-banner.component';
import { SeoService } from '../../core/seo.service';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [RouterLink, WelcomeBannerComponent],
  templateUrl: './home.component.html',
  styleUrl: './home.component.scss',
})
export class HomeComponent implements OnInit {
  private readonly seo = inject(SeoService);

  readonly trustMarks = [
    'Kotlin & Spring',
    'Angular & SSR',
    'Apache Cassandra',
    'AWS CDK',
    'PWA-ready',
  ] as const;

  readonly stats = [
    { value: 'End-to-end', label: 'From CMS to cloud' },
    { value: 'API-first', label: 'Public + admin surfaces' },
    { value: 'SEO + PWA', label: 'Discoverable & installable' },
    { value: 'Tooling', label: 'Utilities your users keep' },
  ] as const;

  readonly offerings = [
    {
      title: 'Fractional engineering',
      body:
        'Senior execution for roadmap delivery, architecture hardening, and team lift—without the hiring cycle.',
    },
    {
      title: 'Platform & backend',
      body:
        'APIs, data models, and integrations you can operate: observability, security baselines, and sane deploy paths.',
    },
    {
      title: 'Frontend & product UX',
      body:
        'Angular experiences that load fast, rank well, and feel cohesive from marketing site to authenticated admin.',
    },
    {
      title: 'DevOps as code',
      body:
        'Docker, CI-shaped workflows, and CDK-friendly infrastructure so environments stay reproducible.',
    },
  ] as const;

  readonly process = [
    { step: '01', title: 'Discover', detail: 'Goals, constraints, and success metrics—aligned before a line of code ships.' },
    { step: '02', title: 'Design', detail: 'Information architecture, API contracts, and UX flows that scale with your org.' },
    { step: '03', title: 'Build', detail: 'Incremental delivery with tests, reviews, and operational hooks from day one.' },
    { step: '04', title: 'Operate', detail: 'Handoff, runbooks, and iteration loops so the system stays healthy in production.' },
  ] as const;

  readonly capabilities = [
    'REST & JWT',
    'Apache Cassandra',
    'SSR & prerender',
    'Service workers',
    'GitHub API',
    'Image tooling',
    'Contact pipelines',
    'IaC patterns',
  ] as const;

  readonly quotes = [
    {
      quote:
        'We needed a site that looked like a real product company—not a PDF résumé. This template is the spine we extended.',
      attribution: 'Practice lead, digital consultancy',
    },
    {
      quote:
        'Having OSS highlights plus a tools page gave our brand a reason for visitors to return—and share.',
      attribution: 'Independent principal engineer',
    },
  ] as const;

  ngOnInit(): void {
    this.seo.setPage({
      title: 'Portfolio & services',
      description:
        'Engineering partner for shipping product-grade sites: portfolio, services, OSS, tools, admin workflows, and AWS-shaped delivery.',
    });
  }
}
