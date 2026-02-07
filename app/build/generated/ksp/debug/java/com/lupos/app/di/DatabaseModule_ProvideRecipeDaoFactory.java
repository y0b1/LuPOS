package com.lupos.app.di;

import com.lupos.app.data.database.LuPOSDatabase;
import com.lupos.app.data.database.dao.RecipeDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideRecipeDaoFactory implements Factory<RecipeDao> {
  private final Provider<LuPOSDatabase> dbProvider;

  public DatabaseModule_ProvideRecipeDaoFactory(Provider<LuPOSDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public RecipeDao get() {
    return provideRecipeDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideRecipeDaoFactory create(Provider<LuPOSDatabase> dbProvider) {
    return new DatabaseModule_ProvideRecipeDaoFactory(dbProvider);
  }

  public static RecipeDao provideRecipeDao(LuPOSDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideRecipeDao(db));
  }
}
