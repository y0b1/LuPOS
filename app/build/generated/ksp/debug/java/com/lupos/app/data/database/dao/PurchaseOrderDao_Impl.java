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
import com.lupos.app.data.database.entity.PurchaseOrder;
import com.lupos.app.data.database.entity.PurchaseOrderItem;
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
public final class PurchaseOrderDao_Impl implements PurchaseOrderDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PurchaseOrder> __insertionAdapterOfPurchaseOrder;

  private final EntityInsertionAdapter<PurchaseOrderItem> __insertionAdapterOfPurchaseOrderItem;

  private final EntityDeletionOrUpdateAdapter<PurchaseOrder> __deletionAdapterOfPurchaseOrder;

  private final EntityDeletionOrUpdateAdapter<PurchaseOrderItem> __deletionAdapterOfPurchaseOrderItem;

  private final EntityDeletionOrUpdateAdapter<PurchaseOrder> __updateAdapterOfPurchaseOrder;

  public PurchaseOrderDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPurchaseOrder = new EntityInsertionAdapter<PurchaseOrder>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `purchase_orders` (`id`,`supplierId`,`supplierName`,`orderNumber`,`orderDate`,`expectedDate`,`receivedDate`,`status`,`totalAmount`,`notes`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PurchaseOrder entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getSupplierId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getSupplierId());
        }
        statement.bindString(3, entity.getSupplierName());
        statement.bindString(4, entity.getOrderNumber());
        statement.bindLong(5, entity.getOrderDate());
        if (entity.getExpectedDate() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getExpectedDate());
        }
        if (entity.getReceivedDate() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getReceivedDate());
        }
        statement.bindString(8, entity.getStatus());
        statement.bindDouble(9, entity.getTotalAmount());
        statement.bindString(10, entity.getNotes());
      }
    };
    this.__insertionAdapterOfPurchaseOrderItem = new EntityInsertionAdapter<PurchaseOrderItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `purchase_order_items` (`id`,`purchaseOrderId`,`productId`,`productName`,`quantity`,`unitCost`,`subtotal`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PurchaseOrderItem entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getPurchaseOrderId());
        if (entity.getProductId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindLong(3, entity.getProductId());
        }
        statement.bindString(4, entity.getProductName());
        statement.bindDouble(5, entity.getQuantity());
        statement.bindDouble(6, entity.getUnitCost());
        statement.bindDouble(7, entity.getSubtotal());
      }
    };
    this.__deletionAdapterOfPurchaseOrder = new EntityDeletionOrUpdateAdapter<PurchaseOrder>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `purchase_orders` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PurchaseOrder entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__deletionAdapterOfPurchaseOrderItem = new EntityDeletionOrUpdateAdapter<PurchaseOrderItem>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `purchase_order_items` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PurchaseOrderItem entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfPurchaseOrder = new EntityDeletionOrUpdateAdapter<PurchaseOrder>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `purchase_orders` SET `id` = ?,`supplierId` = ?,`supplierName` = ?,`orderNumber` = ?,`orderDate` = ?,`expectedDate` = ?,`receivedDate` = ?,`status` = ?,`totalAmount` = ?,`notes` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PurchaseOrder entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getSupplierId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindLong(2, entity.getSupplierId());
        }
        statement.bindString(3, entity.getSupplierName());
        statement.bindString(4, entity.getOrderNumber());
        statement.bindLong(5, entity.getOrderDate());
        if (entity.getExpectedDate() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getExpectedDate());
        }
        if (entity.getReceivedDate() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getReceivedDate());
        }
        statement.bindString(8, entity.getStatus());
        statement.bindDouble(9, entity.getTotalAmount());
        statement.bindString(10, entity.getNotes());
        statement.bindLong(11, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final PurchaseOrder order, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPurchaseOrder.insertAndReturnId(order);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertItem(final PurchaseOrderItem item,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfPurchaseOrderItem.insertAndReturnId(item);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertItems(final List<PurchaseOrderItem> items,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPurchaseOrderItem.insert(items);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final PurchaseOrder order, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPurchaseOrder.handle(order);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteItem(final PurchaseOrderItem item,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfPurchaseOrderItem.handle(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final PurchaseOrder order, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfPurchaseOrder.handle(order);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<PurchaseOrder>> getAll() {
    final String _sql = "SELECT * FROM purchase_orders ORDER BY orderDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"purchase_orders"}, new Callable<List<PurchaseOrder>>() {
      @Override
      @NonNull
      public List<PurchaseOrder> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSupplierId = CursorUtil.getColumnIndexOrThrow(_cursor, "supplierId");
          final int _cursorIndexOfSupplierName = CursorUtil.getColumnIndexOrThrow(_cursor, "supplierName");
          final int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
          final int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
          final int _cursorIndexOfExpectedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDate");
          final int _cursorIndexOfReceivedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "receivedDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<PurchaseOrder> _result = new ArrayList<PurchaseOrder>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PurchaseOrder _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpSupplierId;
            if (_cursor.isNull(_cursorIndexOfSupplierId)) {
              _tmpSupplierId = null;
            } else {
              _tmpSupplierId = _cursor.getLong(_cursorIndexOfSupplierId);
            }
            final String _tmpSupplierName;
            _tmpSupplierName = _cursor.getString(_cursorIndexOfSupplierName);
            final String _tmpOrderNumber;
            _tmpOrderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
            final long _tmpOrderDate;
            _tmpOrderDate = _cursor.getLong(_cursorIndexOfOrderDate);
            final Long _tmpExpectedDate;
            if (_cursor.isNull(_cursorIndexOfExpectedDate)) {
              _tmpExpectedDate = null;
            } else {
              _tmpExpectedDate = _cursor.getLong(_cursorIndexOfExpectedDate);
            }
            final Long _tmpReceivedDate;
            if (_cursor.isNull(_cursorIndexOfReceivedDate)) {
              _tmpReceivedDate = null;
            } else {
              _tmpReceivedDate = _cursor.getLong(_cursorIndexOfReceivedDate);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new PurchaseOrder(_tmpId,_tmpSupplierId,_tmpSupplierName,_tmpOrderNumber,_tmpOrderDate,_tmpExpectedDate,_tmpReceivedDate,_tmpStatus,_tmpTotalAmount,_tmpNotes);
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
  public Object getById(final long id, final Continuation<? super PurchaseOrder> $completion) {
    final String _sql = "SELECT * FROM purchase_orders WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<PurchaseOrder>() {
      @Override
      @Nullable
      public PurchaseOrder call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSupplierId = CursorUtil.getColumnIndexOrThrow(_cursor, "supplierId");
          final int _cursorIndexOfSupplierName = CursorUtil.getColumnIndexOrThrow(_cursor, "supplierName");
          final int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
          final int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
          final int _cursorIndexOfExpectedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDate");
          final int _cursorIndexOfReceivedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "receivedDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final PurchaseOrder _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpSupplierId;
            if (_cursor.isNull(_cursorIndexOfSupplierId)) {
              _tmpSupplierId = null;
            } else {
              _tmpSupplierId = _cursor.getLong(_cursorIndexOfSupplierId);
            }
            final String _tmpSupplierName;
            _tmpSupplierName = _cursor.getString(_cursorIndexOfSupplierName);
            final String _tmpOrderNumber;
            _tmpOrderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
            final long _tmpOrderDate;
            _tmpOrderDate = _cursor.getLong(_cursorIndexOfOrderDate);
            final Long _tmpExpectedDate;
            if (_cursor.isNull(_cursorIndexOfExpectedDate)) {
              _tmpExpectedDate = null;
            } else {
              _tmpExpectedDate = _cursor.getLong(_cursorIndexOfExpectedDate);
            }
            final Long _tmpReceivedDate;
            if (_cursor.isNull(_cursorIndexOfReceivedDate)) {
              _tmpReceivedDate = null;
            } else {
              _tmpReceivedDate = _cursor.getLong(_cursorIndexOfReceivedDate);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _result = new PurchaseOrder(_tmpId,_tmpSupplierId,_tmpSupplierName,_tmpOrderNumber,_tmpOrderDate,_tmpExpectedDate,_tmpReceivedDate,_tmpStatus,_tmpTotalAmount,_tmpNotes);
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
  public Flow<List<PurchaseOrder>> getByStatus(final String status) {
    final String _sql = "SELECT * FROM purchase_orders WHERE status = ? ORDER BY orderDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, status);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"purchase_orders"}, new Callable<List<PurchaseOrder>>() {
      @Override
      @NonNull
      public List<PurchaseOrder> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSupplierId = CursorUtil.getColumnIndexOrThrow(_cursor, "supplierId");
          final int _cursorIndexOfSupplierName = CursorUtil.getColumnIndexOrThrow(_cursor, "supplierName");
          final int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
          final int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
          final int _cursorIndexOfExpectedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDate");
          final int _cursorIndexOfReceivedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "receivedDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<PurchaseOrder> _result = new ArrayList<PurchaseOrder>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PurchaseOrder _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpSupplierId;
            if (_cursor.isNull(_cursorIndexOfSupplierId)) {
              _tmpSupplierId = null;
            } else {
              _tmpSupplierId = _cursor.getLong(_cursorIndexOfSupplierId);
            }
            final String _tmpSupplierName;
            _tmpSupplierName = _cursor.getString(_cursorIndexOfSupplierName);
            final String _tmpOrderNumber;
            _tmpOrderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
            final long _tmpOrderDate;
            _tmpOrderDate = _cursor.getLong(_cursorIndexOfOrderDate);
            final Long _tmpExpectedDate;
            if (_cursor.isNull(_cursorIndexOfExpectedDate)) {
              _tmpExpectedDate = null;
            } else {
              _tmpExpectedDate = _cursor.getLong(_cursorIndexOfExpectedDate);
            }
            final Long _tmpReceivedDate;
            if (_cursor.isNull(_cursorIndexOfReceivedDate)) {
              _tmpReceivedDate = null;
            } else {
              _tmpReceivedDate = _cursor.getLong(_cursorIndexOfReceivedDate);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new PurchaseOrder(_tmpId,_tmpSupplierId,_tmpSupplierName,_tmpOrderNumber,_tmpOrderDate,_tmpExpectedDate,_tmpReceivedDate,_tmpStatus,_tmpTotalAmount,_tmpNotes);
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
  public Flow<List<PurchaseOrder>> getBySupplierId(final long supplierId) {
    final String _sql = "SELECT * FROM purchase_orders WHERE supplierId = ? ORDER BY orderDate DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, supplierId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"purchase_orders"}, new Callable<List<PurchaseOrder>>() {
      @Override
      @NonNull
      public List<PurchaseOrder> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSupplierId = CursorUtil.getColumnIndexOrThrow(_cursor, "supplierId");
          final int _cursorIndexOfSupplierName = CursorUtil.getColumnIndexOrThrow(_cursor, "supplierName");
          final int _cursorIndexOfOrderNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "orderNumber");
          final int _cursorIndexOfOrderDate = CursorUtil.getColumnIndexOrThrow(_cursor, "orderDate");
          final int _cursorIndexOfExpectedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "expectedDate");
          final int _cursorIndexOfReceivedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "receivedDate");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfTotalAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "totalAmount");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final List<PurchaseOrder> _result = new ArrayList<PurchaseOrder>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PurchaseOrder _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final Long _tmpSupplierId;
            if (_cursor.isNull(_cursorIndexOfSupplierId)) {
              _tmpSupplierId = null;
            } else {
              _tmpSupplierId = _cursor.getLong(_cursorIndexOfSupplierId);
            }
            final String _tmpSupplierName;
            _tmpSupplierName = _cursor.getString(_cursorIndexOfSupplierName);
            final String _tmpOrderNumber;
            _tmpOrderNumber = _cursor.getString(_cursorIndexOfOrderNumber);
            final long _tmpOrderDate;
            _tmpOrderDate = _cursor.getLong(_cursorIndexOfOrderDate);
            final Long _tmpExpectedDate;
            if (_cursor.isNull(_cursorIndexOfExpectedDate)) {
              _tmpExpectedDate = null;
            } else {
              _tmpExpectedDate = _cursor.getLong(_cursorIndexOfExpectedDate);
            }
            final Long _tmpReceivedDate;
            if (_cursor.isNull(_cursorIndexOfReceivedDate)) {
              _tmpReceivedDate = null;
            } else {
              _tmpReceivedDate = _cursor.getLong(_cursorIndexOfReceivedDate);
            }
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final double _tmpTotalAmount;
            _tmpTotalAmount = _cursor.getDouble(_cursorIndexOfTotalAmount);
            final String _tmpNotes;
            _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            _item = new PurchaseOrder(_tmpId,_tmpSupplierId,_tmpSupplierName,_tmpOrderNumber,_tmpOrderDate,_tmpExpectedDate,_tmpReceivedDate,_tmpStatus,_tmpTotalAmount,_tmpNotes);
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
  public Flow<List<PurchaseOrderItem>> getItemsByOrder(final long orderId) {
    final String _sql = "SELECT * FROM purchase_order_items WHERE purchaseOrderId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, orderId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"purchase_order_items"}, new Callable<List<PurchaseOrderItem>>() {
      @Override
      @NonNull
      public List<PurchaseOrderItem> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfPurchaseOrderId = CursorUtil.getColumnIndexOrThrow(_cursor, "purchaseOrderId");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductName = CursorUtil.getColumnIndexOrThrow(_cursor, "productName");
          final int _cursorIndexOfQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "quantity");
          final int _cursorIndexOfUnitCost = CursorUtil.getColumnIndexOrThrow(_cursor, "unitCost");
          final int _cursorIndexOfSubtotal = CursorUtil.getColumnIndexOrThrow(_cursor, "subtotal");
          final List<PurchaseOrderItem> _result = new ArrayList<PurchaseOrderItem>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final PurchaseOrderItem _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpPurchaseOrderId;
            _tmpPurchaseOrderId = _cursor.getLong(_cursorIndexOfPurchaseOrderId);
            final Long _tmpProductId;
            if (_cursor.isNull(_cursorIndexOfProductId)) {
              _tmpProductId = null;
            } else {
              _tmpProductId = _cursor.getLong(_cursorIndexOfProductId);
            }
            final String _tmpProductName;
            _tmpProductName = _cursor.getString(_cursorIndexOfProductName);
            final double _tmpQuantity;
            _tmpQuantity = _cursor.getDouble(_cursorIndexOfQuantity);
            final double _tmpUnitCost;
            _tmpUnitCost = _cursor.getDouble(_cursorIndexOfUnitCost);
            final double _tmpSubtotal;
            _tmpSubtotal = _cursor.getDouble(_cursorIndexOfSubtotal);
            _item = new PurchaseOrderItem(_tmpId,_tmpPurchaseOrderId,_tmpProductId,_tmpProductName,_tmpQuantity,_tmpUnitCost,_tmpSubtotal);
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
