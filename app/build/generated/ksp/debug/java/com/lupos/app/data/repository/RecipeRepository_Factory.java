package com.lupos.app.data.repository;

import com.lupos.app.data.database.dao.RecipeDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RecipeRepository_Factory implements Factory<RecipeRepository> {
  private final Provider<RecipeDao> recipeDaoProvider;

  public RecipeRepository_Factory(Provider<RecipeDao> recipeDaoProvider) {
    this.recipeDaoProvider = recipeDaoProvider;
  }

  @Override
  public RecipeRepository get() {
    return newInstance(recipeDaoProvider.get());
  }

  public static RecipeRepository_Factory create(Provider<RecipeDao> recipeDaoProvider) {
    return new RecipeRepository_Factory(recipeDaoProvider);
  }

  public static RecipeRepository newInstance(RecipeDao recipeDao) {
    return new RecipeRepository(recipeDao);
  }
}
