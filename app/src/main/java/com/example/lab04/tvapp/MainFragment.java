package com.example.lab04.tvapp;



import androidx.fragment.app.Fragment;
import android.os.Bundle;
import androidx.leanback.app.BrowseSupportFragment;
import androidx.leanback.widget.ArrayObjectAdapter;
import androidx.leanback.widget.HeaderItem;
import androidx.leanback.widget.ListRow;
import androidx.leanback.widget.ListRowPresenter;

public class MainFragment extends BrowseSupportFragment {

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setupUIElements();
        loadRows();
    }

    private void setupUIElements() {
        setTitle("S3T - Lab 4 TV App");
        setHeadersState(HEADERS_ENABLED);
        setHeadersTransitionOnBackEnabled(true);
        // setBrandColor(ContextCompat.getColor(getContext(), R.color.fastlane_background));
    }

    private void loadRows() {
        ArrayObjectAdapter rowsAdapter = new ArrayObjectAdapter(new ListRowPresenter());
        CardPresenter cardPresenter = new CardPresenter();

        // 1. Tạo 1 danh sách phim ảo (Bình thường bạn gọi API TMDb ở đây)
        ArrayObjectAdapter listRowAdapter = new ArrayObjectAdapter(cardPresenter);

        Movie movie1 = new Movie();
        movie1.setTitle("Stranger Things");
        movie1.setStudio("Netflix");
        movie1.setDescription("A group of young friends witness supernatural forces...");
        movie1.setCardImageUrl("https://image.tmdb.org/t/p/w500/49WJfeN0moxb9IPfGn8OS2X4392.jpg");
        listRowAdapter.add(movie1);

        Movie movie2 = new Movie();
        movie2.setTitle("Sherlock");
        movie2.setStudio("BBC One");
        movie2.setDescription("In this updated take on Sir Arthur Conan Doyle's tales...");
        movie2.setCardImageUrl("https://image.tmdb.org/t/p/w500/7WTsnHkbA0FaG6R9twfFde0I9hl.jpg");
        listRowAdapter.add(movie2);

        // 2. Tạo Header (Series)
        HeaderItem header = new HeaderItem(0, "Series");

        // 3. Đưa danh sách phim vào Hàng ngang (ListRow)
        rowsAdapter.add(new ListRow(header, listRowAdapter));

        // 4. Set Adapter cho màn hình chính
        setAdapter(rowsAdapter);
    }
}