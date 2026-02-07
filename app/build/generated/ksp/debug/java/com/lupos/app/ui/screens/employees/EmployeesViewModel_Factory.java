package com.lupos.app.ui.screens.employees;

import com.lupos.app.data.repository.AttendanceRepository;
import com.lupos.app.data.repository.EmployeeRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class EmployeesViewModel_Factory implements Factory<EmployeesViewModel> {
  private final Provider<EmployeeRepository> employeeRepositoryProvider;

  private final Provider<AttendanceRepository> attendanceRepositoryProvider;

  public EmployeesViewModel_Factory(Provider<EmployeeRepository> employeeRepositoryProvider,
      Provider<AttendanceRepository> attendanceRepositoryProvider) {
    this.employeeRepositoryProvider = employeeRepositoryProvider;
    this.attendanceRepositoryProvider = attendanceRepositoryProvider;
  }

  @Override
  public EmployeesViewModel get() {
    return newInstance(employeeRepositoryProvider.get(), attendanceRepositoryProvider.get());
  }

  public static EmployeesViewModel_Factory create(
      Provider<EmployeeRepository> employeeRepositoryProvider,
      Provider<AttendanceRepository> attendanceRepositoryProvider) {
    return new EmployeesViewModel_Factory(employeeRepositoryProvider, attendanceRepositoryProvider);
  }

  public static EmployeesViewModel newInstance(EmployeeRepository employeeRepository,
      AttendanceRepository attendanceRepository) {
    return new EmployeesViewModel(employeeRepository, attendanceRepository);
  }
}
