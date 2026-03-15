import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PanelProtectora } from './panel-protectora';

describe('PanelProtectora', () => {
  let component: PanelProtectora;
  let fixture: ComponentFixture<PanelProtectora>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PanelProtectora]
    })
    .compileComponents();

    fixture = TestBed.createComponent(PanelProtectora);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
