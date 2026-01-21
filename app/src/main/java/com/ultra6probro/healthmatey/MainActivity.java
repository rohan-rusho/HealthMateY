package com.ultra6probro.healthmatey;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.ultra6probro.healthmatey.fragment.ActivityFragment;
import com.ultra6probro.healthmatey.fragment.BodyMetricsFragment;
import com.ultra6probro.healthmatey.fragment.CaloriesFragment;
import com.ultra6probro.healthmatey.fragment.HydrationFragment;
import com.ultra6probro.healthmatey.fragment.SleepFragment;

public class MainActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);

        // Load the default fragment
        loadFragment(new HydrationFragment());
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment fragment = null;
        int itemId = item.getItemId();
        if (itemId == R.id.navigation_hydration) {
            fragment = new HydrationFragment();
        } else if (itemId == R.id.navigation_body_metrics) {
            fragment = new BodyMetricsFragment();
        } else if (itemId == R.id.navigation_activity) {
            fragment = new ActivityFragment();
        } else if (itemId == R.id.navigation_sleep) {
            fragment = new SleepFragment();
        } else if (itemId == R.id.navigation_calories) {
            fragment = new CaloriesFragment();
        }

        return loadFragment(fragment);
    }

    private boolean loadFragment(Fragment fragment) {
        if (fragment != null) {
            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
            transaction.replace(R.id.fragment_container, fragment);
            transaction.commit();
            return true;
        }
        return false;
    }
}
