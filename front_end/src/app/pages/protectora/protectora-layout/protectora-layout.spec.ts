import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProtectoraLayout } from './protectora-layout';

describe('ProtectoraLayout', () => {
  let component: ProtectoraLayout;
  let fixture: ComponentFixture<ProtectoraLayout>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProtectoraLayout]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProtectoraLayout);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
