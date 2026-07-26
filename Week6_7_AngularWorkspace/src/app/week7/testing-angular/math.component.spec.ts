import { ComponentFixture, TestBed } from '@angular/core/testing';
import { MathComponent } from './math.component';
import { MathService } from './math.service';
import { FormsModule } from '@angular/forms';
import { By } from '@angular/platform-browser';

describe('MathComponent', () => {
  let component: MathComponent;
  let fixture: ComponentFixture<MathComponent>;
  let mathService: MathService;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MathComponent, FormsModule],
      providers: [MathService]
    }).compileComponents();
  });

  beforeEach(() => {
    fixture = TestBed.createComponent(MathComponent);
    component = fixture.componentInstance;
    mathService = TestBed.inject(MathService);
    fixture.detectChanges();
  });

  it('should create the component', () => {
    expect(component).toBeTruthy();
  });

  it('should calculate sum correctly using MathService', () => {
    component.num1 = 5;
    component.num2 = 10;
    
    // Trigger calculateSum
    component.calculateSum();
    
    expect(component.result).toBe(15);
  });

  it('should update DOM when calculation happens', () => {
    component.num1 = 20;
    component.num2 = 5;
    component.calculateDiff();
    
    fixture.detectChanges();
    
    const resultElement = fixture.debugElement.query(By.css('.result')).nativeElement;
    expect(resultElement.textContent).toContain('Result: 15');
  });
});
