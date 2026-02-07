package com.lupos.app.data.database.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.lupos.app.data.database.entity.Attendance;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AttendanceDao_Impl implements AttendanceDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Attendance> __insertionAdapterOfAttendance;

  private final EntityDeletionOrUpdateAdapter<Attendance> __deletionAdapterOfAttendance;

  private final EntityDeletionOrUpdateAdapter<Attendance> __updateAdapterOfAttendance;

  public AttendanceDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfAttendance = new EntityInsertionAdapter<Attendance>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `attendance` (`id`,`employeeId`,`clockIn`,`clockOut`,`date`,`totalHours`,`status`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Attendance entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getEmployeeId());
        statement.bindLong(3, entity.getClockIn());
        if (entity.getClockOut() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getClockOut());
        }
        statement.bindString(5, entity.getDate());
        statement.bindDouble(6, entity.getTotalHours());
        statement.bindString(7, entity.getStatus());
        statement.bindString(8, entity.getNotes());
      }
    };
    this.__deletionAdapterOfAttendance = new EntityDeletionOrUpdateAdapter<Attendance>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `attendance` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Attendance entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfAttendance = new EntityDeletionOrUpdateAdapter<Attendance>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `attendance` SET `id` = ?,`employeeId` = ?,`clockIn` = ?,`clockOut` = ?,`date` = ?,`totalHours` = ?,`status` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Attendance entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getEmployeeId());
        statement.bindLong(3, entity.getClockIn());
        if (entity.getClockOut() == null) {
          statement.bindNull(4);
        } else {
          statement.bindLong(4, entity.getClockOut());
        }
        statement.bindString(5, entity.getDate());
        statement.bindDouble(6, entity.getTotalHours());
        statement.bindString(7, entity.getStatus());
        statement.bindString(8, entity.getNotes());
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final Attendance attendance, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfAttendance.insertAndReturnId(attendance);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Attendance attendance, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfAttendance.handle(attendance);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Attendance attendance, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfAttendance.handle(attendance);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Attendance>> getAll() {
    final String _sql = "SELECT * FROM attendance ORDER BY clockIn DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"attendance"}, new Callable<List<Attendance>>() {
      @Override
      @NonNull
      public List<Attendance> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfClockIn = CursorUtil.getColumnIndexOrThrow(_cursor, "clockIn");
          final int _cursorIndexOfClockOut = CursorUtil.getColumnIndexOrThrow(_cursor, "clockOut");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "totalHours");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<Attendance> _result = new ArrayList<Attendance>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Attendance _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            final long _tmpClockIn;
            _tmpClockIn = _cursor.getLong(_cursorIndexOfClockIn);
            final Long _tmpClockOut;
            if (_cursor.isNull(_cursorIndexOfClockOut)) {
              _tmpClockOut = null;
            } else {
              _tmpClockOut = _cursor.getLong(_cursorIndexOfClockOut);
            }
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final double _tmpTotalHours;
            _tmpTotalHours = _cursor.getDouble(_cursorIndexOfTotalHours);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new Attendance(_tmpId,_tmpEmployeeId,_tmpClockIn,_tmpClockOut,_tmpDate,_tmpTotalHours,_tmpStatus,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<Attendance>> getByEmployee(final long employeeId) {
    final String _sql = "SELECT * FROM attendance WHERE employeeId = ? ORDER BY clockIn DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, employeeId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"attendance"}, new Callable<List<Attendance>>() {
      @Override
      @NonNull
      public List<Attendance> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfClockIn = CursorUtil.getColumnIndexOrThrow(_cursor, "clockIn");
          final int _cursorIndexOfClockOut = CursorUtil.getColumnIndexOrThrow(_cursor, "clockOut");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "totalHours");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<Attendance> _result = new ArrayList<Attendance>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Attendance _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            final long _tmpClockIn;
            _tmpClockIn = _cursor.getLong(_cursorIndexOfClockIn);
            final Long _tmpClockOut;
            if (_cursor.isNull(_cursorIndexOfClockOut)) {
              _tmpClockOut = null;
            } else {
              _tmpClockOut = _cursor.getLong(_cursorIndexOfClockOut);
            }
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final double _tmpTotalHours;
            _tmpTotalHours = _cursor.getDouble(_cursorIndexOfTotalHours);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new Attendance(_tmpId,_tmpEmployeeId,_tmpClockIn,_tmpClockOut,_tmpDate,_tmpTotalHours,_tmpStatus,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<Attendance>> getByDate(final String date) {
    final String _sql = "SELECT * FROM attendance WHERE date = ? ORDER BY clockIn DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, date);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"attendance"}, new Callable<List<Attendance>>() {
      @Override
      @NonNull
      public List<Attendance> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfClockIn = CursorUtil.getColumnIndexOrThrow(_cursor, "clockIn");
          final int _cursorIndexOfClockOut = CursorUtil.getColumnIndexOrThrow(_cursor, "clockOut");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "totalHours");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<Attendance> _result = new ArrayList<Attendance>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Attendance _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            final long _tmpClockIn;
            _tmpClockIn = _cursor.getLong(_cursorIndexOfClockIn);
            final Long _tmpClockOut;
            if (_cursor.isNull(_cursorIndexOfClockOut)) {
              _tmpClockOut = null;
            } else {
              _tmpClockOut = _cursor.getLong(_cursorIndexOfClockOut);
            }
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final double _tmpTotalHours;
            _tmpTotalHours = _cursor.getDouble(_cursorIndexOfTotalHours);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new Attendance(_tmpId,_tmpEmployeeId,_tmpClockIn,_tmpClockOut,_tmpDate,_tmpTotalHours,_tmpStatus,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getByEmployeeAndDate(final long employeeId, final String date,
      final Continuation<? super Attendance> $completion) {
    final String _sql = "SELECT * FROM attendance WHERE employeeId = ? AND date = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, employeeId);
    _argIndex = 2;
    _statement.bindString(_argIndex, date);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Attendance>() {
      @Override
      @Nullable
      public Attendance call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfClockIn = CursorUtil.getColumnIndexOrThrow(_cursor, "clockIn");
          final int _cursorIndexOfClockOut = CursorUtil.getColumnIndexOrThrow(_cursor, "clockOut");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "totalHours");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final Attendance _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            final long _tmpClockIn;
            _tmpClockIn = _cursor.getLong(_cursorIndexOfClockIn);
            final Long _tmpClockOut;
            if (_cursor.isNull(_cursorIndexOfClockOut)) {
              _tmpClockOut = null;
            } else {
              _tmpClockOut = _cursor.getLong(_cursorIndexOfClockOut);
            }
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final double _tmpTotalHours;
            _tmpTotalHours = _cursor.getDouble(_cursorIndexOfTotalHours);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new Attendance(_tmpId,_tmpEmployeeId,_tmpClockIn,_tmpClockOut,_tmpDate,_tmpTotalHours,_tmpStatus,_tmpNotes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getOpenAttendance(final long employeeId,
      final Continuation<? super Attendance> $completion) {
    final String _sql = "SELECT * FROM attendance WHERE employeeId = ? AND clockOut IS NULL ORDER BY clockIn DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, employeeId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Attendance>() {
      @Override
      @Nullable
      public Attendance call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfClockIn = CursorUtil.getColumnIndexOrThrow(_cursor, "clockIn");
          final int _cursorIndexOfClockOut = CursorUtil.getColumnIndexOrThrow(_cursor, "clockOut");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "totalHours");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final Attendance _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            final long _tmpClockIn;
            _tmpClockIn = _cursor.getLong(_cursorIndexOfClockIn);
            final Long _tmpClockOut;
            if (_cursor.isNull(_cursorIndexOfClockOut)) {
              _tmpClockOut = null;
            } else {
              _tmpClockOut = _cursor.getLong(_cursorIndexOfClockOut);
            }
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final double _tmpTotalHours;
            _tmpTotalHours = _cursor.getDouble(_cursorIndexOfTotalHours);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new Attendance(_tmpId,_tmpEmployeeId,_tmpClockIn,_tmpClockOut,_tmpDate,_tmpTotalHours,_tmpStatus,_tmpNotes);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Attendance>> getByDateRange(final String startDate, final String endDate) {
    final String _sql = "SELECT * FROM attendance WHERE date BETWEEN ? AND ? ORDER BY date DESC, clockIn DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, startDate);
    _argIndex = 2;
    _statement.bindString(_argIndex, endDate);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"attendance"}, new Callable<List<Attendance>>() {
      @Override
      @NonNull
      public List<Attendance> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfClockIn = CursorUtil.getColumnIndexOrThrow(_cursor, "clockIn");
          final int _cursorIndexOfClockOut = CursorUtil.getColumnIndexOrThrow(_cursor, "clockOut");
          final int _cursorIndexOfDate = CursorUtil.getColumnIndexOrThrow(_cursor, "date");
          final int _cursorIndexOfTotalHours = CursorUtil.getColumnIndexOrThrow(_cursor, "totalHours");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<Attendance> _result = new ArrayList<Attendance>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Attendance _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpEmployeeId;
            _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            final long _tmpClockIn;
            _tmpClockIn = _cursor.getLong(_cursorIndexOfClockIn);
            final Long _tmpClockOut;
            if (_cursor.isNull(_cursorIndexOfClockOut)) {
              _tmpClockOut = null;
            } else {
              _tmpClockOut = _cursor.getLong(_cursorIndexOfClockOut);
            }
            final String _tmpDate;
            _tmpDate = _cursor.getString(_cursorIndexOfDate);
            final double _tmpTotalHours;
            _tmpTotalHours = _cursor.getDouble(_cursorIndexOfTotalHours);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new Attendance(_tmpId,_tmpEmployeeId,_tmpClockIn,_tmpClockOut,_tmpDate,_tmpTotalHours,_tmpStatus,_tmpNotes);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
