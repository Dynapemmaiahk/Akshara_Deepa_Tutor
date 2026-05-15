package com.aksharadeeptutor.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.collection.LongSparseArray;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import com.aksharadeeptutor.data.entity.Chapter;
import com.aksharadeeptutor.data.entity.Subject;
import com.aksharadeeptutor.data.entity.SubjectWithChapters;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SubjectWithChaptersDao_Impl implements SubjectWithChaptersDao {
  private final RoomDatabase __db;

  public SubjectWithChaptersDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
  }

  @Override
  public Flow<List<SubjectWithChapters>> getAllSubjectsWithChapters() {
    final String _sql = "SELECT * FROM subjects ORDER BY id";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, true, new String[] {"chapters",
        "subjects"}, new Callable<List<SubjectWithChapters>>() {
      @Override
      @NonNull
      public List<SubjectWithChapters> call() throws Exception {
        __db.beginTransaction();
        try {
          final Cursor _cursor = DBUtil.query(__db, _statement, true, null);
          try {
            final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
            final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
            final int _cursorIndexOfIconRes = CursorUtil.getColumnIndexOrThrow(_cursor, "iconRes");
            final LongSparseArray<ArrayList<Chapter>> _collectionChapters = new LongSparseArray<ArrayList<Chapter>>();
            while (_cursor.moveToNext()) {
              final long _tmpKey;
              _tmpKey = _cursor.getLong(_cursorIndexOfId);
              if (!_collectionChapters.containsKey(_tmpKey)) {
                _collectionChapters.put(_tmpKey, new ArrayList<Chapter>());
              }
            }
            _cursor.moveToPosition(-1);
            __fetchRelationshipchaptersAscomAksharadeeptutorDataEntityChapter(_collectionChapters);
            final List<SubjectWithChapters> _result = new ArrayList<SubjectWithChapters>(_cursor.getCount());
            while (_cursor.moveToNext()) {
              final SubjectWithChapters _item;
              final Subject _tmpSubject;
              final long _tmpId;
              _tmpId = _cursor.getLong(_cursorIndexOfId);
              final String _tmpName;
              if (_cursor.isNull(_cursorIndexOfName)) {
                _tmpName = null;
              } else {
                _tmpName = _cursor.getString(_cursorIndexOfName);
              }
              final String _tmpIconRes;
              if (_cursor.isNull(_cursorIndexOfIconRes)) {
                _tmpIconRes = null;
              } else {
                _tmpIconRes = _cursor.getString(_cursorIndexOfIconRes);
              }
              _tmpSubject = new Subject(_tmpId,_tmpName,_tmpIconRes);
              final ArrayList<Chapter> _tmpChaptersCollection;
              final long _tmpKey_1;
              _tmpKey_1 = _cursor.getLong(_cursorIndexOfId);
              _tmpChaptersCollection = _collectionChapters.get(_tmpKey_1);
              _item = new SubjectWithChapters(_tmpSubject,_tmpChaptersCollection);
              _result.add(_item);
            }
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            _cursor.close();
          }
        } finally {
          __db.endTransaction();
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

  private void __fetchRelationshipchaptersAscomAksharadeeptutorDataEntityChapter(
      @NonNull final LongSparseArray<ArrayList<Chapter>> _map) {
    if (_map.isEmpty()) {
      return;
    }
    if (_map.size() > RoomDatabase.MAX_BIND_PARAMETER_CNT) {
      RelationUtil.recursiveFetchLongSparseArray(_map, true, (map) -> {
        __fetchRelationshipchaptersAscomAksharadeeptutorDataEntityChapter(map);
        return Unit.INSTANCE;
      });
      return;
    }
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT `id`,`subjectId`,`title`,`isCompleted`,`masteryScore` FROM `chapters` WHERE `subjectId` IN (");
    final int _inputSize = _map.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _stmt = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int i = 0; i < _map.size(); i++) {
      final long _item = _map.keyAt(i);
      _stmt.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final Cursor _cursor = DBUtil.query(__db, _stmt, false, null);
    try {
      final int _itemKeyIndex = CursorUtil.getColumnIndex(_cursor, "subjectId");
      if (_itemKeyIndex == -1) {
        return;
      }
      final int _cursorIndexOfId = 0;
      final int _cursorIndexOfSubjectId = 1;
      final int _cursorIndexOfTitle = 2;
      final int _cursorIndexOfIsCompleted = 3;
      final int _cursorIndexOfMasteryScore = 4;
      while (_cursor.moveToNext()) {
        final long _tmpKey;
        _tmpKey = _cursor.getLong(_itemKeyIndex);
        final ArrayList<Chapter> _tmpRelation = _map.get(_tmpKey);
        if (_tmpRelation != null) {
          final Chapter _item_1;
          final long _tmpId;
          _tmpId = _cursor.getLong(_cursorIndexOfId);
          final long _tmpSubjectId;
          _tmpSubjectId = _cursor.getLong(_cursorIndexOfSubjectId);
          final String _tmpTitle;
          if (_cursor.isNull(_cursorIndexOfTitle)) {
            _tmpTitle = null;
          } else {
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
          }
          final boolean _tmpIsCompleted;
          final int _tmp;
          _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
          _tmpIsCompleted = _tmp != 0;
          final float _tmpMasteryScore;
          _tmpMasteryScore = _cursor.getFloat(_cursorIndexOfMasteryScore);
          _item_1 = new Chapter(_tmpId,_tmpSubjectId,_tmpTitle,_tmpIsCompleted,_tmpMasteryScore);
          _tmpRelation.add(_item_1);
        }
      }
    } finally {
      _cursor.close();
    }
  }
}
