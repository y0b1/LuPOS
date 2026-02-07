package com.lupos.app.ui.screens.dashboard;

import com.lupos.app.data.repository.EmployeeRepository;
import com.lupos.app.data.repository.ProductRepository;
import com.lupos.app.data.repository.ShiftRepository;
import com.lupos.app.data.repository.TransactionRepository;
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
public final class DashboardViewModel_Factory implements Factory<DashboardViewModel> {
  private final Provider<TransactionRepository> transactionRepositoryProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<EmployeeRepository> employeeRepositoryProvider;

  private final Provider<ShiftRepository> shiftRepositoryProvider;

  public DashboardViewModel_Factory(Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<EmployeeRepository> employeeRepositoryProvider,
      Provider<ShiftRepository> shiftRepositoryProvider) {
    this.transactionRepositoryProvider = transactionRepositoryProvider;
    this.productRepositoryProvider = productRepositoryProvider;
    this.employeeRepositoryProvider = employeeRepositoryProvider;
    this.shiftRepositoryProvider = shiftRepositoryProvider;
  }

  @Override
  public DashboardViewModel get() {
    return newInstance(transactionRepositoryProvider.get(), productRepositoryProvider.get(), employeeRepositoryProvider.get(), shiftRepositoryProvider.get());
  }

  public static DashboardViewModel_Factory create(
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<EmployeeRepository> employeeRepositoryProvider,
      Provider<ShiftRepository> shiftRepositoryProvider) {
    return new DashboardViewModel_Factory(transactionRepositoryProvider, productRepositoryProvider, employeeRepositoryProvider, shiftRepositoryProvider);
  }

  public static DashboardViewModel newInstance(TransactionRepository transactionRepository,
      ProductRepository productRepository, EmployeeRepository employeeRepository,
      ShiftRepository shiftRepository) {
    return new DashboardViewModel(transactionRepository, productRepository, employeeRepository, shiftRepository);
  }
}
