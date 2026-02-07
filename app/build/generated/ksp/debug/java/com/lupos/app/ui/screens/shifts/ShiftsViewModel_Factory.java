package com.lupos.app.ui.screens.shifts;

import com.lupos.app.data.repository.EmployeeRepository;
import com.lupos.app.data.repository.ExpenseRepository;
import com.lupos.app.data.repository.ShiftRepository;
import com.lupos.app.data.repository.TransactionRepository;
import com.lupos.app.util.PreferencesManager;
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
public final class ShiftsViewModel_Factory implements Factory<ShiftsViewModel> {
  private final Provider<ShiftRepository> shiftRepositoryProvider;

  private final Provider<TransactionRepository> transactionRepositoryProvider;

  private final Provider<ExpenseRepository> expenseRepositoryProvider;

  private final Provider<EmployeeRepository> employeeRepositoryProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public ShiftsViewModel_Factory(Provider<ShiftRepository> shiftRepositoryProvider,
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<ExpenseRepository> expenseRepositoryProvider,
      Provider<EmployeeRepository> employeeRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.shiftRepositoryProvider = shiftRepositoryProvider;
    this.transactionRepositoryProvider = transactionRepositoryProvider;
    this.expenseRepositoryProvider = expenseRepositoryProvider;
    this.employeeRepositoryProvider = employeeRepositoryProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public ShiftsViewModel get() {
    return newInstance(shiftRepositoryProvider.get(), transactionRepositoryProvider.get(), expenseRepositoryProvider.get(), employeeRepositoryProvider.get(), preferencesManagerProvider.get());
  }

  public static ShiftsViewModel_Factory create(Provider<ShiftRepository> shiftRepositoryProvider,
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<ExpenseRepository> expenseRepositoryProvider,
      Provider<EmployeeRepository> employeeRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new ShiftsViewModel_Factory(shiftRepositoryProvider, transactionRepositoryProvider, expenseRepositoryProvider, employeeRepositoryProvider, preferencesManagerProvider);
  }

  public static ShiftsViewModel newInstance(ShiftRepository shiftRepository,
      TransactionRepository transactionRepository, ExpenseRepository expenseRepository,
      EmployeeRepository employeeRepository, PreferencesManager preferencesManager) {
    return new ShiftsViewModel(shiftRepository, transactionRepository, expenseRepository, employeeRepository, preferencesManager);
  }
}
