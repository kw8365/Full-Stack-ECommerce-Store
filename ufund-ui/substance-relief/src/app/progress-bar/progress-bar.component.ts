import { Component, OnInit } from '@angular/core';
import { NeedService } from '../need.service';
import { finalize, Observable } from 'rxjs';
import { Progress } from '../progress';
import { UpdateService } from '../update.service';

@Component({
  selector: 'app-progress-bar',
  templateUrl: './progress-bar.component.html',
  styleUrls: ['./progress-bar.component.css']
})
export class ProgressBarComponent implements OnInit {
  goal$: Observable<number>;
  total$: Observable<number>;
  private goal: number = 0;
  private total: number = 0;
  percent: number = 0;

  constructor(private needService: NeedService, private updateService: UpdateService){
    this.goal$ = needService.getGoal();
    this.total$ = needService.getTotal();
    this.updateLocals();
  }

  ngOnInit(): void{
    this.updateService.progressUpdated$.subscribe(()=>{this.updateLocals();});
  }

  updateLocals(): void{
    this.needService.getProgress().pipe(finalize(()=>{
      console.log(this.goal,this.total);
    })).subscribe((progress: Progress)=>{
        this.goal = progress.goal;
        this.total = progress.total;
        this.percent = Math.round(this.total/this.goal*1000)/10;
    });
    this.goal$ = this.needService.getGoal();
    this.total$ = this.needService.getTotal();
  }
}
