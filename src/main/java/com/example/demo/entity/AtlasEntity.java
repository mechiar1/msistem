package com.example.demo.entity;

import java.math.BigDecimal;
import java.sql.Date;

import org.seasar.doma.Column;
import org.seasar.doma.Entity;
import org.seasar.doma.Id;
import org.seasar.doma.Table;

import lombok.Data;

@Entity
@Table(name = "ATLAS_EARTH_DATA_DAY")
@Data
public class AtlasEntity {
//　日付
	@Id
	private Date date;
// ブースト数
	// ×20
	@Column(name = "boost_twenty")
	private Integer boostTwenty;
	// ×50
	@Column(name = "boost_fifty")
	private Integer boostFifty;
//　所有土地
	// ノーマル
	@Column(name = "normal_land")
	private Integer normalLand;
	// レア
	@Column(name = "rare_land")
	private Integer rareLand;
	// エピック
	@Column(name = "epic_land")
	private Integer epicLand;
	// レジェンド
	@Column(name = "legend_land")
	private Integer legendLand;
	// 収入/秒
	@Column(name = "seconds_income")
	private BigDecimal  secondsIncome;
}
