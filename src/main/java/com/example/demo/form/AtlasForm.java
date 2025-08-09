package com.example.demo.form;

import java.math.BigDecimal;
import java.sql.Date;

import lombok.Data;

@Data
public class AtlasForm {

// 日付
	// 日
	private Date date;
	// 月
	private Integer dateMonth;
	
// ブースト数
	// ×20
	private Integer boostTwenty;
	// ×50
	private Integer boostFifty;
	
// 土地
	// 0.0000000011
	private Integer normalLand;
	// 0.0000000016
	private Integer rareLand;
	// 0.0000000022
	private Integer epicLand;
	// 0.0000000044
	private Integer legendLand;
	// 所持数
	private Integer totalPossession;
	// 収入/秒
	private BigDecimal secondsIncome;
	// 収入/時間
	private BigDecimal dayIncome;

}
