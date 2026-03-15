import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ProtectorasList } from './protectoras-list';

describe('ProtectorasList', () => {
  let component: ProtectorasList;
  let fixture: ComponentFixture<ProtectorasList>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ProtectorasList]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ProtectorasList);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
