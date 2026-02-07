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
import com.lupos.app.data.database.entity.Shift;
import java.lang.Class;
import java.lang.Double;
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
public final class ShiftDao_Impl implements ShiftDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Shift> __insertionAdapterOfShift;

  private final EntityDeletionOrUpdateAdapter<Shift> __deletionAdapterOfShift;

  private final EntityDeletionOrUpdateAdapter<Shift> __updateAdapterOfShift;

  public ShiftDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfShift = new EntityInsertionAdapter<Shift>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `shifts` (`id`,`employeeId`,`employeeName`,`startTime`,`endTime`,`openingCash`,`closingCash`,`expectedCash`,`totalSales`,`totalCashSales`,`totalCardSales`,`totalMobileSales`,`totalOnlineSales`,`totalExpenses`,`transactionCount`,`variance`,`status`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Shift entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getEmployeeId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getEmployeeId());
        }
        statement.bindString(3, entity.getEmployeeName());
        statement.bindLong(4, entity.getStartTime());
        if (entity.getEndTime() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getEndTime());
        }
        statement.bindDouble(6, entity.getOpeningCash());
        if (entity.getClosingCash() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getClosingCash());
        }
        statement.bindDouble(8, entity.getExpectedCash());
        statement.bindDouble(9, entity.getTotalSales());
        statement.bindDouble(10, entity.getTotalCashSales());
        statement.bindDouble(11, entity.getTotalCardSales());
        statement.bindDouble(12, entity.getTotalMobileSales());
        statement.bindDouble(13, entity.getTotalOnlineSales());
        statement.bindDouble(14, entity.getTotalExpenses());
        statement.bindLong(15, entity.getTransactionCount());
        statement.bindDouble(16, entity.getVariance());
        statement.bindString(17, entity.getStatus());
        statement.bindString(18, entity.getNotes());
      }
    };
    this.__deletionAdapterOfShift = new EntityDeletionOrUpdateAdapter<Shift>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `shifts` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Shift entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfShift = new EntityDeletionOrUpdateAdapter<Shift>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `shifts` SET `id` = ?,`employeeId` = ?,`employeeName` = ?,`startTime` = ?,`endTime` = ?,`openingCash` = ?,`closingCash` = ?,`expectedCash` = ?,`totalSales` = ?,`totalCashSales` = ?,`totalCardSales` = ?,`totalMobileSales` = ?,`totalOnlineSales` = ?,`totalExpenses` = ?,`transactionCount` = ?,`variance` = ?,`status` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Shift entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getEmployeeId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getEmployeeId());
        }
        statement.bindString(3, entity.getEmployeeName());
        statement.bindLong(4, entity.getStartTime());
        if (entity.getEndTime() == null) {
          statement.bindNull(5);
        } else {
          statement.bindLong(5, entity.getEndTime());
        }
        statement.bindDouble(6, entity.getOpeningCash());
        if (entity.getClosingCash() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getClosingCash());
        }
        statement.bindDouble(8, entity.getExpectedCash());
        statement.bindDouble(9, entity.getTotalSales());
        statement.bindDouble(10, entity.getTotalCashSales());
        statement.bindDouble(11, entity.getTotalCardSales());
        statement.bindDouble(12, entity.getTotalMobileSales());
        statement.bindDouble(13, entity.getTotalOnlineSales());
        statement.bindDouble(14, entity.getTotalExpenses());
        statement.bindLong(15, entity.getTransactionCount());
        statement.bindDouble(16, entity.getVariance());
        statement.bindString(17, entity.getStatus());
        statement.bindString(18, entity.getNotes());
        statement.bindLong(19, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final Shift shift, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfShift.insertAndReturnId(shift);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final Shift shift, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfShift.handle(shift);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final Shift shift, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfShift.handle(shift);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<Shift>> getAll() {
    final String _sql = "SELECT * FROM shifts ORDER BY startTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"shifts"}, new Callable<List<Shift>>() {
      @Override
      @NonNull
      public List<Shift> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfEmployeeName = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeName");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfOpeningCash = CursorUtil.getColumnIndexOrThrow(_cursor, "openingCash");
          final int _cursorIndexOfClosingCash = CursorUtil.getColumnIndexOrThrow(_cursor, "closingCash");
          final int _cursorIndexOfExpectedCash = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedCash");
          final int _cursorIndexOfTotalSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSales");
          final int _cursorIndexOfTotalCashSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCashSales");
          final int _cursorIndexOfTotalCardSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCardSales");
          final int _cursorIndexOfTotalMobileSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalMobileSales");
          final int _cursorIndexOfTotalOnlineSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalOnlineSales");
          final int _cursorIndexOfTotalExpenses = CursorUtil.getColumnIndexOrThrow(_cursor, "totalExpenses");
          final int _cursorIndexOfTransactionCount = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionCount");
          final int _cursorIndexOfVariance = CursorUtil.getColumnIndexOrThrow(_cursor, "variance");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<Shift> _result = new ArrayList<Shift>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Shift _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            }
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final double _tmpOpeningCash;
            _tmpOpeningCash = _cursor.getDouble(_cursorIndexOfOpeningCash);
            final Double _tmpClosingCash;
            if (_cursor.isNull(_cursorIndexOfClosingCash)) {
              _tmpClosingCash = null;
            } else {
              _tmpClosingCash = _cursor.getDouble(_cursorIndexOfClosingCash);
            }
            final double _tmpExpectedCash;
            _tmpExpectedCash = _cursor.getDouble(_cursorIndexOfExpectedCash);
            final double _tmpTotalSales;
            _tmpTotalSales = _cursor.getDouble(_cursorIndexOfTotalSales);
            final double _tmpTotalCashSales;
            _tmpTotalCashSales = _cursor.getDouble(_cursorIndexOfTotalCashSales);
            final double _tmpTotalCardSales;
            _tmpTotalCardSales = _cursor.getDouble(_cursorIndexOfTotalCardSales);
            final double _tmpTotalMobileSales;
            _tmpTotalMobileSales = _cursor.getDouble(_cursorIndexOfTotalMobileSales);
            final double _tmpTotalOnlineSales;
            _tmpTotalOnlineSales = _cursor.getDouble(_cursorIndexOfTotalOnlineSales);
            final double _tmpTotalExpenses;
            _tmpTotalExpenses = _cursor.getDouble(_cursorIndexOfTotalExpenses);
            final int _tmpTransactionCount;
            _tmpTransactionCount = _cursor.getInt(_cursorIndexOfTransactionCount);
            final double _tmpVariance;
            _tmpVariance = _cursor.getDouble(_cursorIndexOfVariance);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new Shift(_tmpId,_tmpEmployeeId,_tmpEmployeeName,_tmpStartTime,_tmpEndTime,_tmpOpeningCash,_tmpClosingCash,_tmpExpectedCash,_tmpTotalSales,_tmpTotalCashSales,_tmpTotalCardSales,_tmpTotalMobileSales,_tmpTotalOnlineSales,_tmpTotalExpenses,_tmpTransactionCount,_tmpVariance,_tmpStatus,_tmpNotes);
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
  public Object getById(final long id, final Continuation<? super Shift> $completion) {
    final String _sql = "SELECT * FROM shifts WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Shift>() {
      @Override
      @Nullable
      public Shift call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfEmployeeName = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeName");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfOpeningCash = CursorUtil.getColumnIndexOrThrow(_cursor, "openingCash");
          final int _cursorIndexOfClosingCash = CursorUtil.getColumnIndexOrThrow(_cursor, "closingCash");
          final int _cursorIndexOfExpectedCash = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedCash");
          final int _cursorIndexOfTotalSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSales");
          final int _cursorIndexOfTotalCashSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCashSales");
          final int _cursorIndexOfTotalCardSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCardSales");
          final int _cursorIndexOfTotalMobileSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalMobileSales");
          final int _cursorIndexOfTotalOnlineSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalOnlineSales");
          final int _cursorIndexOfTotalExpenses = CursorUtil.getColumnIndexOrThrow(_cursor, "totalExpenses");
          final int _cursorIndexOfTransactionCount = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionCount");
          final int _cursorIndexOfVariance = CursorUtil.getColumnIndexOrThrow(_cursor, "variance");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final Shift _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            }
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final double _tmpOpeningCash;
            _tmpOpeningCash = _cursor.getDouble(_cursorIndexOfOpeningCash);
            final Double _tmpClosingCash;
            if (_cursor.isNull(_cursorIndexOfClosingCash)) {
              _tmpClosingCash = null;
            } else {
              _tmpClosingCash = _cursor.getDouble(_cursorIndexOfClosingCash);
            }
            final double _tmpExpectedCash;
            _tmpExpectedCash = _cursor.getDouble(_cursorIndexOfExpectedCash);
            final double _tmpTotalSales;
            _tmpTotalSales = _cursor.getDouble(_cursorIndexOfTotalSales);
            final double _tmpTotalCashSales;
            _tmpTotalCashSales = _cursor.getDouble(_cursorIndexOfTotalCashSales);
            final double _tmpTotalCardSales;
            _tmpTotalCardSales = _cursor.getDouble(_cursorIndexOfTotalCardSales);
            final double _tmpTotalMobileSales;
            _tmpTotalMobileSales = _cursor.getDouble(_cursorIndexOfTotalMobileSales);
            final double _tmpTotalOnlineSales;
            _tmpTotalOnlineSales = _cursor.getDouble(_cursorIndexOfTotalOnlineSales);
            final double _tmpTotalExpenses;
            _tmpTotalExpenses = _cursor.getDouble(_cursorIndexOfTotalExpenses);
            final int _tmpTransactionCount;
            _tmpTransactionCount = _cursor.getInt(_cursorIndexOfTransactionCount);
            final double _tmpVariance;
            _tmpVariance = _cursor.getDouble(_cursorIndexOfVariance);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new Shift(_tmpId,_tmpEmployeeId,_tmpEmployeeName,_tmpStartTime,_tmpEndTime,_tmpOpeningCash,_tmpClosingCash,_tmpExpectedCash,_tmpTotalSales,_tmpTotalCashSales,_tmpTotalCardSales,_tmpTotalMobileSales,_tmpTotalOnlineSales,_tmpTotalExpenses,_tmpTransactionCount,_tmpVariance,_tmpStatus,_tmpNotes);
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
  public Object getOpenShift(final long employeeId, final Continuation<? super Shift> $completion) {
    final String _sql = "SELECT * FROM shifts WHERE employeeId = ? AND status = 'Open' LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, employeeId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Shift>() {
      @Override
      @Nullable
      public Shift call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfEmployeeName = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeName");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfOpeningCash = CursorUtil.getColumnIndexOrThrow(_cursor, "openingCash");
          final int _cursorIndexOfClosingCash = CursorUtil.getColumnIndexOrThrow(_cursor, "closingCash");
          final int _cursorIndexOfExpectedCash = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedCash");
          final int _cursorIndexOfTotalSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSales");
          final int _cursorIndexOfTotalCashSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCashSales");
          final int _cursorIndexOfTotalCardSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCardSales");
          final int _cursorIndexOfTotalMobileSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalMobileSales");
          final int _cursorIndexOfTotalOnlineSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalOnlineSales");
          final int _cursorIndexOfTotalExpenses = CursorUtil.getColumnIndexOrThrow(_cursor, "totalExpenses");
          final int _cursorIndexOfTransactionCount = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionCount");
          final int _cursorIndexOfVariance = CursorUtil.getColumnIndexOrThrow(_cursor, "variance");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final Shift _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            }
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final double _tmpOpeningCash;
            _tmpOpeningCash = _cursor.getDouble(_cursorIndexOfOpeningCash);
            final Double _tmpClosingCash;
            if (_cursor.isNull(_cursorIndexOfClosingCash)) {
              _tmpClosingCash = null;
            } else {
              _tmpClosingCash = _cursor.getDouble(_cursorIndexOfClosingCash);
            }
            final double _tmpExpectedCash;
            _tmpExpectedCash = _cursor.getDouble(_cursorIndexOfExpectedCash);
            final double _tmpTotalSales;
            _tmpTotalSales = _cursor.getDouble(_cursorIndexOfTotalSales);
            final double _tmpTotalCashSales;
            _tmpTotalCashSales = _cursor.getDouble(_cursorIndexOfTotalCashSales);
            final double _tmpTotalCardSales;
            _tmpTotalCardSales = _cursor.getDouble(_cursorIndexOfTotalCardSales);
            final double _tmpTotalMobileSales;
            _tmpTotalMobileSales = _cursor.getDouble(_cursorIndexOfTotalMobileSales);
            final double _tmpTotalOnlineSales;
            _tmpTotalOnlineSales = _cursor.getDouble(_cursorIndexOfTotalOnlineSales);
            final double _tmpTotalExpenses;
            _tmpTotalExpenses = _cursor.getDouble(_cursorIndexOfTotalExpenses);
            final int _tmpTransactionCount;
            _tmpTransactionCount = _cursor.getInt(_cursorIndexOfTransactionCount);
            final double _tmpVariance;
            _tmpVariance = _cursor.getDouble(_cursorIndexOfVariance);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new Shift(_tmpId,_tmpEmployeeId,_tmpEmployeeName,_tmpStartTime,_tmpEndTime,_tmpOpeningCash,_tmpClosingCash,_tmpExpectedCash,_tmpTotalSales,_tmpTotalCashSales,_tmpTotalCardSales,_tmpTotalMobileSales,_tmpTotalOnlineSales,_tmpTotalExpenses,_tmpTransactionCount,_tmpVariance,_tmpStatus,_tmpNotes);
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
  public Object getAnyOpenShift(final Continuation<? super Shift> $completion) {
    final String _sql = "SELECT * FROM shifts WHERE status = 'Open' LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Shift>() {
      @Override
      @Nullable
      public Shift call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfEmployeeName = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeName");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfOpeningCash = CursorUtil.getColumnIndexOrThrow(_cursor, "openingCash");
          final int _cursorIndexOfClosingCash = CursorUtil.getColumnIndexOrThrow(_cursor, "closingCash");
          final int _cursorIndexOfExpectedCash = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedCash");
          final int _cursorIndexOfTotalSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSales");
          final int _cursorIndexOfTotalCashSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCashSales");
          final int _cursorIndexOfTotalCardSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCardSales");
          final int _cursorIndexOfTotalMobileSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalMobileSales");
          final int _cursorIndexOfTotalOnlineSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalOnlineSales");
          final int _cursorIndexOfTotalExpenses = CursorUtil.getColumnIndexOrThrow(_cursor, "totalExpenses");
          final int _cursorIndexOfTransactionCount = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionCount");
          final int _cursorIndexOfVariance = CursorUtil.getColumnIndexOrThrow(_cursor, "variance");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final Shift _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            }
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final double _tmpOpeningCash;
            _tmpOpeningCash = _cursor.getDouble(_cursorIndexOfOpeningCash);
            final Double _tmpClosingCash;
            if (_cursor.isNull(_cursorIndexOfClosingCash)) {
              _tmpClosingCash = null;
            } else {
              _tmpClosingCash = _cursor.getDouble(_cursorIndexOfClosingCash);
            }
            final double _tmpExpectedCash;
            _tmpExpectedCash = _cursor.getDouble(_cursorIndexOfExpectedCash);
            final double _tmpTotalSales;
            _tmpTotalSales = _cursor.getDouble(_cursorIndexOfTotalSales);
            final double _tmpTotalCashSales;
            _tmpTotalCashSales = _cursor.getDouble(_cursorIndexOfTotalCashSales);
            final double _tmpTotalCardSales;
            _tmpTotalCardSales = _cursor.getDouble(_cursorIndexOfTotalCardSales);
            final double _tmpTotalMobileSales;
            _tmpTotalMobileSales = _cursor.getDouble(_cursorIndexOfTotalMobileSales);
            final double _tmpTotalOnlineSales;
            _tmpTotalOnlineSales = _cursor.getDouble(_cursorIndexOfTotalOnlineSales);
            final double _tmpTotalExpenses;
            _tmpTotalExpenses = _cursor.getDouble(_cursorIndexOfTotalExpenses);
            final int _tmpTransactionCount;
            _tmpTransactionCount = _cursor.getInt(_cursorIndexOfTransactionCount);
            final double _tmpVariance;
            _tmpVariance = _cursor.getDouble(_cursorIndexOfVariance);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new Shift(_tmpId,_tmpEmployeeId,_tmpEmployeeName,_tmpStartTime,_tmpEndTime,_tmpOpeningCash,_tmpClosingCash,_tmpExpectedCash,_tmpTotalSales,_tmpTotalCashSales,_tmpTotalCardSales,_tmpTotalMobileSales,_tmpTotalOnlineSales,_tmpTotalExpenses,_tmpTransactionCount,_tmpVariance,_tmpStatus,_tmpNotes);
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
  public Flow<List<Shift>> getOpenShifts() {
    final String _sql = "SELECT * FROM shifts WHERE status = 'Open'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"shifts"}, new Callable<List<Shift>>() {
      @Override
      @NonNull
      public List<Shift> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfEmployeeName = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeName");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfOpeningCash = CursorUtil.getColumnIndexOrThrow(_cursor, "openingCash");
          final int _cursorIndexOfClosingCash = CursorUtil.getColumnIndexOrThrow(_cursor, "closingCash");
          final int _cursorIndexOfExpectedCash = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedCash");
          final int _cursorIndexOfTotalSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSales");
          final int _cursorIndexOfTotalCashSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCashSales");
          final int _cursorIndexOfTotalCardSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCardSales");
          final int _cursorIndexOfTotalMobileSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalMobileSales");
          final int _cursorIndexOfTotalOnlineSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalOnlineSales");
          final int _cursorIndexOfTotalExpenses = CursorUtil.getColumnIndexOrThrow(_cursor, "totalExpenses");
          final int _cursorIndexOfTransactionCount = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionCount");
          final int _cursorIndexOfVariance = CursorUtil.getColumnIndexOrThrow(_cursor, "variance");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<Shift> _result = new ArrayList<Shift>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Shift _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            }
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final double _tmpOpeningCash;
            _tmpOpeningCash = _cursor.getDouble(_cursorIndexOfOpeningCash);
            final Double _tmpClosingCash;
            if (_cursor.isNull(_cursorIndexOfClosingCash)) {
              _tmpClosingCash = null;
            } else {
              _tmpClosingCash = _cursor.getDouble(_cursorIndexOfClosingCash);
            }
            final double _tmpExpectedCash;
            _tmpExpectedCash = _cursor.getDouble(_cursorIndexOfExpectedCash);
            final double _tmpTotalSales;
            _tmpTotalSales = _cursor.getDouble(_cursorIndexOfTotalSales);
            final double _tmpTotalCashSales;
            _tmpTotalCashSales = _cursor.getDouble(_cursorIndexOfTotalCashSales);
            final double _tmpTotalCardSales;
            _tmpTotalCardSales = _cursor.getDouble(_cursorIndexOfTotalCardSales);
            final double _tmpTotalMobileSales;
            _tmpTotalMobileSales = _cursor.getDouble(_cursorIndexOfTotalMobileSales);
            final double _tmpTotalOnlineSales;
            _tmpTotalOnlineSales = _cursor.getDouble(_cursorIndexOfTotalOnlineSales);
            final double _tmpTotalExpenses;
            _tmpTotalExpenses = _cursor.getDouble(_cursorIndexOfTotalExpenses);
            final int _tmpTransactionCount;
            _tmpTransactionCount = _cursor.getInt(_cursorIndexOfTransactionCount);
            final double _tmpVariance;
            _tmpVariance = _cursor.getDouble(_cursorIndexOfVariance);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new Shift(_tmpId,_tmpEmployeeId,_tmpEmployeeName,_tmpStartTime,_tmpEndTime,_tmpOpeningCash,_tmpClosingCash,_tmpExpectedCash,_tmpTotalSales,_tmpTotalCashSales,_tmpTotalCardSales,_tmpTotalMobileSales,_tmpTotalOnlineSales,_tmpTotalExpenses,_tmpTransactionCount,_tmpVariance,_tmpStatus,_tmpNotes);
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
  public Flow<List<Shift>> getByDateRange(final long startTime, final long endTime) {
    final String _sql = "SELECT * FROM shifts WHERE startTime BETWEEN ? AND ? ORDER BY startTime DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, startTime);
    _argIndex = 2;
    _statement.bindLong(_argIndex, endTime);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"shifts"}, new Callable<List<Shift>>() {
      @Override
      @NonNull
      public List<Shift> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfEmployeeId = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeId");
          final int _cursorIndexOfEmployeeName = CursorUtil.getColumnIndexOrThrow(_cursor, "employeeName");
          final int _cursorIndexOfStartTime = CursorUtil.getColumnIndexOrThrow(_cursor, "startTime");
          final int _cursorIndexOfEndTime = CursorUtil.getColumnIndexOrThrow(_cursor, "endTime");
          final int _cursorIndexOfOpeningCash = CursorUtil.getColumnIndexOrThrow(_cursor, "openingCash");
          final int _cursorIndexOfClosingCash = CursorUtil.getColumnIndexOrThrow(_cursor, "closingCash");
          final int _cursorIndexOfExpectedCash = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedCash");
          final int _cursorIndexOfTotalSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalSales");
          final int _cursorIndexOfTotalCashSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCashSales");
          final int _cursorIndexOfTotalCardSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalCardSales");
          final int _cursorIndexOfTotalMobileSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalMobileSales");
          final int _cursorIndexOfTotalOnlineSales = CursorUtil.getColumnIndexOrThrow(_cursor, "totalOnlineSales");
          final int _cursorIndexOfTotalExpenses = CursorUtil.getColumnIndexOrThrow(_cursor, "totalExpenses");
          final int _cursorIndexOfTransactionCount = CursorUtil.getColumnIndexOrThrow(_cursor, "transactionCount");
          final int _cursorIndexOfVariance = CursorUtil.getColumnIndexOrThrow(_cursor, "variance");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<Shift> _result = new ArrayList<Shift>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Shift _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpEmployeeId;
            if (_cursor.isNull(_cursorIndexOfEmployeeId)) {
              _tmpEmployeeId = null;
            } else {
              _tmpEmployeeId = _cursor.getLong(_cursorIndexOfEmployeeId);
            }
            final String _tmpEmployeeName;
            _tmpEmployeeName = _cursor.getString(_cursorIndexOfEmployeeName);
            final long _tmpStartTime;
            _tmpStartTime = _cursor.getLong(_cursorIndexOfStartTime);
            final Long _tmpEndTime;
            if (_cursor.isNull(_cursorIndexOfEndTime)) {
              _tmpEndTime = null;
            } else {
              _tmpEndTime = _cursor.getLong(_cursorIndexOfEndTime);
            }
            final double _tmpOpeningCash;
            _tmpOpeningCash = _cursor.getDouble(_cursorIndexOfOpeningCash);
            final Double _tmpClosingCash;
            if (_cursor.isNull(_cursorIndexOfClosingCash)) {
              _tmpClosingCash = null;
            } else {
              _tmpClosingCash = _cursor.getDouble(_cursorIndexOfClosingCash);
            }
            final double _tmpExpectedCash;
            _tmpExpectedCash = _cursor.getDouble(_cursorIndexOfExpectedCash);
            final double _tmpTotalSales;
            _tmpTotalSales = _cursor.getDouble(_cursorIndexOfTotalSales);
            final double _tmpTotalCashSales;
            _tmpTotalCashSales = _cursor.getDouble(_cursorIndexOfTotalCashSales);
            final double _tmpTotalCardSales;
            _tmpTotalCardSales = _cursor.getDouble(_cursorIndexOfTotalCardSales);
            final double _tmpTotalMobileSales;
            _tmpTotalMobileSales = _cursor.getDouble(_cursorIndexOfTotalMobileSales);
            final double _tmpTotalOnlineSales;
            _tmpTotalOnlineSales = _cursor.getDouble(_cursorIndexOfTotalOnlineSales);
            final double _tmpTotalExpenses;
            _tmpTotalExpenses = _cursor.getDouble(_cursorIndexOfTotalExpenses);
            final int _tmpTransactionCount;
            _tmpTransactionCount = _cursor.getInt(_cursorIndexOfTransactionCount);
            final double _tmpVariance;
            _tmpVariance = _cursor.getDouble(_cursorIndexOfVariance);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new Shift(_tmpId,_tmpEmployeeId,_tmpEmployeeName,_tmpStartTime,_tmpEndTime,_tmpOpeningCash,_tmpClosingCash,_tmpExpectedCash,_tmpTotalSales,_tmpTotalCashSales,_tmpTotalCardSales,_tmpTotalMobileSales,_tmpTotalOnlineSales,_tmpTotalExpenses,_tmpTransactionCount,_tmpVariance,_tmpStatus,_tmpNotes);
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
