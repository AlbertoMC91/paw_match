import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProtectoraEditarMascota } from './protectora-editar-mascota';

describe('ProtectoraEditarMascota', () => {
  let component: ProtectoraEditarMascota;
  let fixture: ComponentFixture<ProtectoraEditarMascota>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProtectoraEditarMascota]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProtectoraEditarMascota);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
