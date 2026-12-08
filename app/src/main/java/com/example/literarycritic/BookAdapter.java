package com.example.literarycritic;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BookAdapter extends BaseAdapter {
    private final Context context;
    private final List<Book> books = new ArrayList<>();

    public BookAdapter(Context context) {
        this.context = context;
    }
    public void setBooks(List<Book> newBooks) {
        books.clear();
        if (newBooks != null) {
            books.addAll(newBooks);
        }
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return books.size();
    }

    @Override
    public Book getItem(int position) {
        return books.get(position);
    }

    @Override
    public long getItemId(int position) {
        return books.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(context)
                    .inflate(R.layout.item_book, parent, false);
        }
        Book book = getItem(position);

        TextView titleText = view.findViewById(R.id.titleText);
        TextView authorText = view.findViewById(R.id.authorText);
        TextView metaText = view.findViewById(R.id.metaText);
        TextView statusText = view.findViewById(R.id.statusText);
        TextView ratingText = view.findViewById(R.id.ratingText);
        TextView reviewCountText = view.findViewById(R.id.reviewCountText);

        titleText.setText(book.getTitle());
        authorText.setText(book.getAuthor());
        metaText.setText(book.getMetaText());
        statusText.setText(book.getStatusText());
        if (book.getReviewCount() > 0) {
            ratingText.setVisibility(View.VISIBLE);
            ratingText.setText(String.format(Locale.getDefault(),
                    "★ %.1f", book.getAverageRating()));
            reviewCountText.setVisibility(View.VISIBLE);
            reviewCountText.setText(book.getReviewCount() + " отз.");
        }
        else{
            reviewCountText.setVisibility(View.VISIBLE);
            reviewCountText.setText(book.getReviewCount() + " отз.");
        }
        return view;
    }
}
