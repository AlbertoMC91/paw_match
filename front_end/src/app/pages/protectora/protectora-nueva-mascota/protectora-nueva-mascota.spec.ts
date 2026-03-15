import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProtectoraNuevaMascota } from './protectora-nueva-mascota';

describe('ProtectoraNuevaMascota', () => {
  let component: ProtectoraNuevaMascota;
  let fixture: ComponentFixture<ProtectoraNuevaMascota>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProtectoraNuevaMascota]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProtectoraNuevaMascota);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
