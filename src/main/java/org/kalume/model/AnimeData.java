package org.kalume.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "anime_data")
public class AnimeData extends Model {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="title")
    private String animeTitle;

    @Column(name="score",scale=2)
    private Double score;

    @Column(name="genres")
    private String genres;

    @Column(name="episodes",scale=2)
    private Double episodes;

    @Column(name="synopsis")
    private String synopsys;

    @Column(name="popularity")
    private Integer popularity;

    @Column(name="members")
    private Integer members;

    @Column(name="studios")
    private String studios;

    @Column(name="year")
    private Double year;

    public String getAnimeTitle() {
        return animeTitle;
    }

    public void setAnimeTitle(String animeTitle) {
        this.animeTitle = animeTitle;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public String getGenres() {
        return genres;
    }

    public void setGenres(String genres) {
        this.genres = genres;
    }

    public Double getEpisodes() {
        return episodes;
    }

    public void setEpisodes(Double episodes) {
        this.episodes = episodes;
    }

    public String getSynopsys() {
        return synopsys;
    }

    public void setSynopsys(String synopsys) {
        this.synopsys = synopsys;
    }

    public Integer getPopularity() {
        return popularity;
    }

    public void setPopularity(Integer popularity) {
        this.popularity = popularity;
    }

    public Integer getMembers() {
        return members;
    }

    public void setMembers(Integer members) {
        this.members = members;
    }

    public String getStudios() {
        return studios;
    }

    public void setStudios(String studios) {
        this.studios = studios;
    }

    public Double getYear() {
        return year;
    }

    public void setYear(Double year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "AnimeData{" +
                "animeTitle='" + animeTitle + '\'' +
                ", score=" + score +
                ", genres='" + genres + '\'' +
                ", episodes=" + episodes +
                ", synopsys='" + synopsys + '\'' +
                ", popularity=" + popularity +
                ", members=" + members +
                ", studios='" + studios + '\'' +
                ", year=" + year +
                '}';
    }
}
