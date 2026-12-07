package com.fatboydevelopers.animalssounds;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

/** The page with Settings, About and Rank Us. */
public class MenuFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.menu_layout, container, false);

        view.findViewById(R.id.menu_button_settings).setOnClickListener(
                v -> new SettingsDialog(requireContext()).show());

        view.findViewById(R.id.menu_button_about).setOnClickListener(
                v -> new AlertDialog.Builder(requireContext())
                        .setTitle(R.string.title_about_us)
                        .setMessage(R.string.message_about_us)
                        .setIcon(R.mipmap.ic_launcher)
                        .show());

        view.findViewById(R.id.menu_button_store).setOnClickListener(
                v -> StoreButton.openStorePage(requireContext()));

        return view;
    }
}
