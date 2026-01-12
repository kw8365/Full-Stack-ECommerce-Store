import { ComponentFixture, TestBed } from '@angular/core/testing';

import { NeedsLogComponent } from './needslog.component';

describe('NeedslogComponent', () => {
  let component: NeedsLogComponent;
  let fixture: ComponentFixture<NeedsLogComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [NeedsLogComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(NeedsLogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
