package com.example.demo.service;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.Calendar;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dao.AtlasDao;
import com.example.demo.dao.AtlasDataDao;
import com.example.demo.entity.AtlasEntity;
import com.example.demo.form.AtlasForm;

@Service
public class AtlasService {
	
	@Autowired
	AtlasDao atlasDao;
	@Autowired
	AtlasDataDao atlasDataDao;
	
	private static String SESSION_KEY = "atlasForm";
	private final BigDecimal nomal = BigDecimal.valueOf(0.0000000011);
	private final BigDecimal rare = BigDecimal.valueOf(0.0000000016);
	private final BigDecimal epic  = BigDecimal.valueOf(0.0000000022);
	private final BigDecimal legend = BigDecimal.valueOf(0.0000000044);
	
//　毎晩12時に自動で実行する処理
	
// ロード時に実行されるサービス
	public AtlasForm atlasShokigamenService(HttpSession session) {
		AtlasForm atlasForm = (AtlasForm) session.getAttribute(SESSION_KEY);
		if (atlasForm == null) {
			atlasForm = new AtlasForm();
			atlasForm.setDayIncome(BigDecimal.valueOf(0));
			atlasForm.setBoostTwenty(0);
			atlasForm.setBoostFifty(0);
            session.setAttribute(SESSION_KEY, atlasForm);
        }
		
		AtlasEntity entity = atlasDao.load();
	    Integer boostTwenty = entity.getBoostTwenty();
	    Integer boostFifty = entity.getBoostFifty();
	    BigDecimal  secondsIncome = entity.getSecondsIncome();
	    BigDecimal hourIncome = secondsIncome
	    		.multiply(BigDecimal.valueOf(60 * 60));
	    BigDecimal dayIncome = hourIncome
	    		.multiply(BigDecimal.valueOf(24 - boostTwenty - boostFifty))
	    		.add(hourIncome.multiply(BigDecimal.valueOf(boostTwenty * 20)))
	    		.add(hourIncome.multiply(BigDecimal.valueOf(boostFifty * 50)))
	    		.stripTrailingZeros();
	    
	    
	    atlasForm.setBoostTwenty(boostTwenty);
	    atlasForm.setBoostFifty(boostFifty);
	    atlasForm.setSecondsIncome(secondsIncome);
	    atlasForm.setDayIncome(dayIncome);
	    atlasForm.setNormalLand(entity.getNormalLand());
	    atlasForm.setRareLand(entity.getRareLand());
	    atlasForm.setEpicLand(entity.getEpicLand());
	    atlasForm.setLegendLand(entity.getLegendLand());
	    
	    session.setAttribute(SESSION_KEY, atlasForm); 
	    
	    return atlasForm;
	}
	
//　登録ボタン押下時の処理
	@Transactional
	public AtlasForm atlasTouroku(HttpSession session, AtlasForm form) {
		// 	今日の日付を取得する。
		Calendar cal = Calendar.getInstance();
		Date today = Date.valueOf(Integer.toString(cal.get(Calendar.YEAR)) 
				+ "-" +
				Integer.toString(cal.get(Calendar.MONTH) + 1)
				+ "-" +
				Integer.toString(cal.get(Calendar.DATE)));
		
		// セレクトして今日日付の場合は、更新。違ければデータを追加する←一旦なし
		
		AtlasEntity entity = new AtlasEntity();
		BeanUtils.copyProperties(form, entity);
		entity.setDate(today);
		
		//　同じ日付のデータを更新
		int result = atlasDataDao.tourokuData(entity);
		int setTemp = atlasDataDao.tourokuDataTemp(entity);
//		if (result == 1) {
//			
//		}
		AtlasEntity tempEntity = atlasDao.load();
	    Integer boostTwenty = entity.getBoostTwenty();
	    Integer boostFifty = entity.getBoostFifty();
	    BigDecimal  secondsIncome = tempEntity.getSecondsIncome();
	    BigDecimal hourIncome = secondsIncome
	    		.multiply(BigDecimal.valueOf(3600));
	    BigDecimal dayIncome = hourIncome
	    		.multiply(BigDecimal.valueOf(24 - boostTwenty - boostFifty))
	    		.add(hourIncome.multiply(BigDecimal.valueOf(boostTwenty * 20)))
	    		.add(hourIncome.multiply(BigDecimal.valueOf(boostFifty * 50)))
	    		.stripTrailingZeros();
	    
	    AtlasForm atlasFormData = new AtlasForm();
	    atlasFormData.setBoostTwenty(boostTwenty);
	    atlasFormData.setBoostFifty(boostFifty);
	    atlasFormData.setSecondsIncome(secondsIncome);
	    atlasFormData.setDayIncome(dayIncome);
	    atlasFormData.setNormalLand(tempEntity.getNormalLand());
	    atlasFormData.setRareLand(tempEntity.getRareLand());
	    atlasFormData.setEpicLand(tempEntity.getEpicLand());
	    atlasFormData.setLegendLand(tempEntity.getLegendLand());
		
		return atlasFormData;
	}


}
