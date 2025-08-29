package com.patrickzedler.tertiary;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import com.google.android.material.color.DynamicColors;
import com.patrickzedler.tertiary.databinding.ActivityMainBinding;
import com.patrickzedler.tertiary.behavior.SystemBarBehavior;

public class MainActivity extends AppCompatActivity {

  ActivityMainBinding binding;

  @Override
  protected void onCreate(@Nullable Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
    DynamicColors.applyToActivityIfAvailable(this);

    binding = ActivityMainBinding.inflate(getLayoutInflater());
    setContentView(binding.getRoot());

    new SystemBarBehavior(this).setUp(binding.appBar, binding.container);
  }

  @Override
  protected void onDestroy() {
    super.onDestroy();
    binding = null;
  }
}
