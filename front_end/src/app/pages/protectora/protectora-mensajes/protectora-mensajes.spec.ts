import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProtectoraMensajes } from './protectora-mensajes';

describe('ProtectoraMensajes', () => {
  let component: ProtectoraMensajes;
  let fixture: ComponentFixture<ProtectoraMensajes>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProtectoraMensajes]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProtectoraMensajes);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
