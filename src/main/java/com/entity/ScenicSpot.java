package com.entity;

public class ScenicSpot {
    private Long id;
    private String name;
    private String address;
    private String introduction;
    private String openingHours;
    private Double rating;
    private String suggestedTime;
    private String suggestedSeason;
    private String ticketPrice;
    private String tips;
    private String province; // 从地址提取的省份
    private Integer ticketPriceNum; // 转换为数字的票价，免费为0

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public String getOpeningHours() {
        return openingHours;
    }

    public void setOpeningHours(String openingHours) {
        this.openingHours = openingHours;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public String getSuggestedTime() {
        return suggestedTime;
    }

    public void setSuggestedTime(String suggestedTime) {
        this.suggestedTime = suggestedTime;
    }

    public String getSuggestedSeason() {
        return suggestedSeason;
    }

    public void setSuggestedSeason(String suggestedSeason) {
        this.suggestedSeason = suggestedSeason;
    }

    public String getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(String ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getTips() {
        return tips;
    }

    public void setTips(String tips) {
        this.tips = tips;
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province;
    }

    public Integer getTicketPriceNum() {
        return ticketPriceNum;
    }

    public void setTicketPriceNum(Integer ticketPriceNum) {
        this.ticketPriceNum = ticketPriceNum;
    }
}
