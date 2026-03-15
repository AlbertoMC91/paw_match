import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProtectoraSolicitudes } from './protectora-solicitudes';

describe('ProtectoraSolicitudes', () => {
  let component: ProtectoraSolicitudes;
  let fixture: ComponentFixture<ProtectoraSolicitudes>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProtectoraSolicitudes]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProtectoraSolicitudes);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
