import { Component, ElementRef, OnInit, ViewChild, AfterViewChecked } from '@angular/core';
import { NeedsLogService } from '../needslog.service';
import { UpdateService } from '../update.service';

@Component({
  selector: 'app-needs-log',
  templateUrl: './needslog.component.html',
  styleUrls: ['./needslog.component.css']
})
export class NeedsLogComponent implements OnInit {
  logs: string[] = [];
  errorMessage: string | null = null;
  @ViewChild('scrollContainer') private scrollContainer!: ElementRef;

  constructor(private needslogService: NeedsLogService, private updateService: UpdateService) {}

  ngOnInit(): void {
    this.fetchLogs();
    this.updateService.progressUpdated$.subscribe(()=>{this.fetchLogs()});
  }

  ngAfterViewChecked() {
    this.scrollToBottom();
  }

  scrollToBottom(): void {
    try {
      this.scrollContainer.nativeElement.scrollTop = this.scrollContainer.nativeElement.scrollHeight;
    } catch(err) { 
      console.error(err); 
    }
  }

  fetchLogs(): void {
    this.needslogService.getLogs().subscribe({
      next: (data) => {
        this.logs = data;
        this.errorMessage = null;  // Reset any previous error message
      },
      error: (err) => {
        console.error('Error fetching logs:', err);
        this.errorMessage = 'Failed to load logs. Please try again later.';  // Display user-friendly error message
      }
    });
  }
}

