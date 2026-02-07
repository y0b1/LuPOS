package com.lupos.app.data.repository;

import com.lupos.app.data.database.dao.AttendanceDao;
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
public final class AttendanceRepository_Factory implements Factory<AttendanceRepository> {
  private final Provider<AttendanceDao> attendanceDaoProvider;

  public AttendanceRepository_Factory(Provider<AttendanceDao> attendanceDaoProvider) {
    this.attendanceDaoProvider = attendanceDaoProvider;
  }

  @Override
  public AttendanceRepository get() {
    return newInstance(attendanceDaoProvider.get());
  }

  public static AttendanceRepository_Factory create(Provider<AttendanceDao> attendanceDaoProvider) {
    return new AttendanceRepository_Factory(attendanceDaoProvider);
  }

  public static AttendanceRepository newInstance(AttendanceDao attendanceDao) {
    return new AttendanceRepository(attendanceDao);
  }
}
