import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProtectoraMascotas } from './protectora-mascotas';

describe('ProtectoraMascotas', () => {
  let component: ProtectoraMascotas;
  let fixture: ComponentFixture<ProtectoraMascotas>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProtectoraMascotas]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProtectoraMascotas);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
