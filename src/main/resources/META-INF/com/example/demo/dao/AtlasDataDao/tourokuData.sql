UPDATE atlas_earth_data_day
SET
  /*%if entity.boostTwenty != null */
    boost_twenty = /* entity.boostTwenty */0
  /*%end */
  /*%if entity.boostFifty != null */
    , boost_fifty = /* entity.boostFifty */0
  /*%end */
WHERE
  /*%if entity.date != null */
    date = /* entity.date */0
  /*%end */