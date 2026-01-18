package com.example.drink_order_system;

import android.annotation.SuppressLint;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;

public class RootActivity extends AppCompatActivity implements RadioGroup.OnCheckedChangeListener {

    private RadioGroup rg_tab_bar;
    private RadioButton rb_order;
    private Fragment fg_order;
    private Fragment fg_shop;
    private Fragment fg_bill;
    private FragmentManager fManager;
    private String userName;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_root);
        userName = getIntent().getStringExtra("userName");
        System.out.println("username in oncreate in rootActivity " + userName);
        fManager = getFragmentManager();
        rg_tab_bar = findViewById(R.id.rg_tab);
        rg_tab_bar.setOnCheckedChangeListener(this);
        rb_order = findViewById(R.id.rb_order);
        rb_order.setChecked(true);
        defaultFragment();
    }

    public void defaultFragment() {
        FragmentTransaction fTransaction = fManager.beginTransaction();
        fg_order = new OrderFragment();
        fTransaction.add(R.id.ly_content, fg_order);
        fTransaction.show(fg_order);
        fTransaction.commit();
    }

    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        FragmentTransaction fTransaction = fManager.beginTransaction();
        hideAllFragment(fTransaction);
        switch (checkedId) {
            case R.id.rb_order:
                if (fg_order == null) {
                    fg_order = new OrderFragment();
                    fTransaction.add(R.id.ly_content, fg_order);
                }
                fTransaction.show(fg_order);
                break;
            case R.id.rb_bill:
                if (fg_bill == null) {
                    fg_bill = BillFragment.newInstance(userName);
                    fTransaction.add(R.id.ly_content, fg_bill);
                }
                fTransaction.show(fg_bill);
                break;
            case R.id.rb_shop:
                if (fg_shop == null) {
                    fg_shop = ShopFragment.newInstance(userName);
                    fTransaction.add(R.id.ly_content, fg_shop);
                }
                fTransaction.show(fg_shop);
                break;
        }
        fTransaction.commit();
    }

    private void hideAllFragment(FragmentTransaction fragmentTransaction) {
        if (fg_order != null) fragmentTransaction.hide(fg_order);
        if (fg_bill != null) fragmentTransaction.hide(fg_bill);
        if (fg_shop != null) fragmentTransaction.hide(fg_shop);
    }
}
