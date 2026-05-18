import { Component, inject, OnInit } from '@angular/core';
import { SeoService } from '../../core/seo.service';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-tools-page',
  standalone: true,
  templateUrl: './tools-page.component.html',
  styleUrl: './tools-page.component.scss',
})
export class ToolsPageComponent implements OnInit {
  private readonly seo = inject(SeoService);
  readonly apiBase = environment.apiUrl;

  compressMessage = '';
  docMessage = '';

  ngOnInit(): void {
    this.seo.setPage({
      title: 'Tools',
      description: 'Lightweight utilities: image compression today; document conversion pipelines ready to wire.',
    });
  }

  async onCompress(ev: Event): Promise<void> {
    const input = ev.target as HTMLInputElement;
    const file = input.files?.[0];
    if (!file) return;
    const fd = new FormData();
    fd.append('file', file);
    const res = await fetch(`${this.apiBase}/api/tools/image/compress`, { method: 'POST', body: fd });
    if (!res.ok) {
      this.compressMessage = 'Compression failed. Is the API running on port 8080?';
      return;
    }
    const blob = await res.blob();
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = 'compressed.jpg';
    a.click();
    URL.revokeObjectURL(url);
    this.compressMessage = 'Download started.';
  }

  setDocHint(kind: 'doc' | 'pdf'): void {
    this.docMessage =
      kind === 'doc'
        ? 'DOC→PDF is stubbed (501) until a worker is connected.'
        : 'PDF→DOC is stubbed (501) until a parser/export pipeline exists.';
  }
}
