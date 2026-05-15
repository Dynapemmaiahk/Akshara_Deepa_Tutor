package com.aksharadeeptutor.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.aksharadeeptutor.data.entity.Question;
import java.lang.Class;
import java.lang.Exception;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class QuestionDao_Impl implements QuestionDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Question> __insertionAdapterOfQuestion;

  public QuestionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfQuestion = new EntityInsertionAdapter<Question>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `questions` (`id`,`chapterId`,`questionText`,`optionA`,`optionB`,`optionC`,`optionD`,`correctOption`,`explanation`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final Question entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getChapterId());
        if (entity.getQuestionText() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getQuestionText());
        }
        if (entity.getOptionA() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getOptionA());
        }
        if (entity.getOptionB() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getOptionB());
        }
        if (entity.getOptionC() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getOptionC());
        }
        if (entity.getOptionD() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getOptionD());
        }
        if (entity.getCorrectOption() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getCorrectOption());
        }
        if (entity.getExplanation() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getExplanation());
        }
      }
    };
  }

  @Override
  public Object insertAll(final List<Question> questions,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfQuestion.insert(questions);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object get5RandomQuestions(final long chapterId,
      final Continuation<? super List<Question>> $completion) {
    final String _sql = "SELECT * FROM questions WHERE chapterId = ? ORDER BY RANDOM() LIMIT 5";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, chapterId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<Question>>() {
      @Override
      @NonNull
      public List<Question> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfChapterId = CursorUtil.getColumnIndexOrThrow(_cursor, "chapterId");
          final int _cursorIndexOfQuestionText = CursorUtil.getColumnIndexOrThrow(_cursor, "questionText");
          final int _cursorIndexOfOptionA = CursorUtil.getColumnIndexOrThrow(_cursor, "optionA");
          final int _cursorIndexOfOptionB = CursorUtil.getColumnIndexOrThrow(_cursor, "optionB");
          final int _cursorIndexOfOptionC = CursorUtil.getColumnIndexOrThrow(_cursor, "optionC");
          final int _cursorIndexOfOptionD = CursorUtil.getColumnIndexOrThrow(_cursor, "optionD");
          final int _cursorIndexOfCorrectOption = CursorUtil.getColumnIndexOrThrow(_cursor, "correctOption");
          final int _cursorIndexOfExplanation = CursorUtil.getColumnIndexOrThrow(_cursor, "explanation");
          final List<Question> _result = new ArrayList<Question>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Question _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpChapterId;
            _tmpChapterId = _cursor.getLong(_cursorIndexOfChapterId);
            final String _tmpQuestionText;
            if (_cursor.isNull(_cursorIndexOfQuestionText)) {
              _tmpQuestionText = null;
            } else {
              _tmpQuestionText = _cursor.getString(_cursorIndexOfQuestionText);
            }
            final String _tmpOptionA;
            if (_cursor.isNull(_cursorIndexOfOptionA)) {
              _tmpOptionA = null;
            } else {
              _tmpOptionA = _cursor.getString(_cursorIndexOfOptionA);
            }
            final String _tmpOptionB;
            if (_cursor.isNull(_cursorIndexOfOptionB)) {
              _tmpOptionB = null;
            } else {
              _tmpOptionB = _cursor.getString(_cursorIndexOfOptionB);
            }
            final String _tmpOptionC;
            if (_cursor.isNull(_cursorIndexOfOptionC)) {
              _tmpOptionC = null;
            } else {
              _tmpOptionC = _cursor.getString(_cursorIndexOfOptionC);
            }
            final String _tmpOptionD;
            if (_cursor.isNull(_cursorIndexOfOptionD)) {
              _tmpOptionD = null;
            } else {
              _tmpOptionD = _cursor.getString(_cursorIndexOfOptionD);
            }
            final String _tmpCorrectOption;
            if (_cursor.isNull(_cursorIndexOfCorrectOption)) {
              _tmpCorrectOption = null;
            } else {
              _tmpCorrectOption = _cursor.getString(_cursorIndexOfCorrectOption);
            }
            final String _tmpExplanation;
            if (_cursor.isNull(_cursorIndexOfExplanation)) {
              _tmpExplanation = null;
            } else {
              _tmpExplanation = _cursor.getString(_cursorIndexOfExplanation);
            }
            _item = new Question(_tmpId,_tmpChapterId,_tmpQuestionText,_tmpOptionA,_tmpOptionB,_tmpOptionC,_tmpOptionD,_tmpCorrectOption,_tmpExplanation);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
