package com.lupos.app.ui.screens.reports;

import com.lupos.app.data.repository.ExpenseRepository;
import com.lupos.app.data.repository.ProductRepository;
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
public final class ReportsViewModel_Factory implements Factory<ReportsViewModel> {
  private final Provider<TransactionRepository> transactionRepositoryProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<ExpenseRepository> expenseRepositoryProvider;

  public ReportsViewModel_Factory(Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<ExpenseRepository> expenseRepositoryProvider) {
    this.transactionRepositoryProvider = transactionRepositoryProvider;
    this.productRepositoryProvider = productRepositoryProvider;
    this.expenseRepositoryProvider = expenseRepositoryProvider;
  }

  @Override
  public ReportsViewModel get() {
    return newInstance(transactionRepositoryProvider.get(), productRepositoryProvider.get(), expenseRepositoryProvider.get());
  }

  public static ReportsViewModel_Factory create(
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<ExpenseRepository> expenseRepositoryProvider) {
    return new ReportsViewModel_Factory(transactionRepositoryProvider, productRepositoryProvider, expenseRepositoryProvider);
  }

  public static ReportsViewModel newInstance(TransactionRepository transactionRepository,
      ProductRepository productRepository, ExpenseRepository expenseRepository) {
    return new ReportsViewModel(transactionRepository, productRepository, expenseRepository);
  }
}
