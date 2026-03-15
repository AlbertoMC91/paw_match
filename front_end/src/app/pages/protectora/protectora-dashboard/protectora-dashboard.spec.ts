import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProtectoraDashboard } from './protectora-dashboard';

describe('ProtectoraDashboard', () => {
  let component: ProtectoraDashboard;
  let fixture: ComponentFixture<ProtectoraDashboard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProtectoraDashboard]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProtectoraDashboard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
