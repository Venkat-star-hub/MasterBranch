import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EmployeeUploadComponent } from './employee-upload';

describe('EmployeeUpload', () => {
  let component: EmployeeUploadComponent;
  let fixture: ComponentFixture<EmployeeUploadComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EmployeeUploadComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(EmployeeUploadComponent);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
