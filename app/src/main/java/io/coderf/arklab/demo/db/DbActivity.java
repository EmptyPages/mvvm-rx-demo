package io.coderf.arklab.demo.db;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import io.coderf.arklab.common.base.SimpleRequestUi;
import io.coderf.arklab.demo.R;

/**
 * DB 演示页：插入 / 清空 / LiveData 列表。
 *
 * @author fz
 * @version 1.0
 * @since 1.0
 */
public class DbActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etAge;
    private TextView tvCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_db);

        etName = findViewById(R.id.et_name);
        etAge = findViewById(R.id.et_age);
        tvCount = findViewById(R.id.tv_count);

        DbViewModel viewModel = new ViewModelProvider(this).get(DbViewModel.class);
        viewModel.setRequestUi(new SimpleRequestUi(this));

        PersonAdapter adapter = new PersonAdapter();
        RecyclerView recyclerView = findViewById(R.id.rv_persons);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        viewModel.getPersons().observe(this, persons -> {
            adapter.submit(persons);
            tvCount.setText("共 " + (persons != null ? persons.size() : 0)
                    + " 条（LiveData 自动刷新）");
        });

        findViewById(R.id.btn_insert).setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (TextUtils.isEmpty(name)) {
                Toast.makeText(this, "请输入姓名", Toast.LENGTH_SHORT).show();
                return;
            }
            int age = 0;
            String ageText = etAge.getText().toString().trim();
            if (!TextUtils.isEmpty(ageText)) {
                age = Integer.parseInt(ageText);
            }
            viewModel.insertPerson(name, age);
        });

        findViewById(R.id.btn_clear).setOnClickListener(v -> viewModel.clearAll());
    }
}
