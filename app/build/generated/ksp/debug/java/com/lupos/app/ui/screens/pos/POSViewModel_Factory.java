package com.lupos.app.ui.screens.pos;

import com.lupos.app.data.repository.ProductRepository;
import com.lupos.app.data.repository.RecipeRepository;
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
public final class POSViewModel_Factory implements Factory<POSViewModel> {
  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<TransactionRepository> transactionRepositoryProvider;

  private final Provider<RecipeRepository> recipeRepositoryProvider;

  private final Provider<ShiftRepository> shiftRepositoryProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public POSViewModel_Factory(Provider<ProductRepository> productRepositoryProvider,
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<RecipeRepository> recipeRepositoryProvider,
      Provider<ShiftRepository> shiftRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
    this.transactionRepositoryProvider = transactionRepositoryProvider;
    this.recipeRepositoryProvider = recipeRepositoryProvider;
    this.shiftRepositoryProvider = shiftRepositoryProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public POSViewModel get() {
    return newInstance(productRepositoryProvider.get(), transactionRepositoryProvider.get(), recipeRepositoryProvider.get(), shiftRepositoryProvider.get(), preferencesManagerProvider.get());
  }

  public static POSViewModel_Factory create(Provider<ProductRepository> productRepositoryProvider,
      Provider<TransactionRepository> transactionRepositoryProvider,
      Provider<RecipeRepository> recipeRepositoryProvider,
      Provider<ShiftRepository> shiftRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new POSViewModel_Factory(productRepositoryProvider, transactionRepositoryProvider, recipeRepositoryProvider, shiftRepositoryProvider, preferencesManagerProvider);
  }

  public static POSViewModel newInstance(ProductRepository productRepository,
      TransactionRepository transactionRepository, RecipeRepository recipeRepository,
      ShiftRepository shiftRepository, PreferencesManager preferencesManager) {
    return new POSViewModel(productRepository, transactionRepository, recipeRepository, shiftRepository, preferencesManager);
  }
}
