UPDATE atlas_earth_temporary
SET
  /*%if entity.boostTwenty != null */
    boost_twenty = /* entity.boostTwenty */0
  /*%end */
  /*%if entity.boostFifty != null */
    /*%if entity.boostTwenty != null */, /*%end */
    boost_fifty = /* entity.boostFifty */0
  /*%end */