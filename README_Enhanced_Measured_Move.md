# Enhanced Measured Move Levels Indicator

## Overview
This is a significantly improved version of the Measured Move Levels indicator that provides better performance, more features, and cleaner visual presentation for trading analysis.

## Key Improvements

### 1. **Performance & Memory Management**
- **Array-based storage**: Uses Pine Script arrays to efficiently manage swing points instead of creating unlimited variables
- **Controlled object creation**: Limits the number of lines and labels to prevent memory issues
- **Smart cleanup**: Automatically removes old swing data to maintain performance
- **Maximum object limits**: Set to 500 lines and 500 labels to prevent TradingView performance issues

### 2. **Enhanced User Controls**

#### Swing Detection Settings
- **Pivot Lookback Bars**: Adjustable from 1-50 bars for swing detection sensitivity
- **Minimum Swing Size %**: Filters out small movements (0.01% to 10.0%) to focus on significant swings

#### Display Settings
- **Show/Hide Long/Short Levels**: Independent control for bullish and bearish setups
- **Max Recent Levels**: Control how many recent swing levels to display (1-5)
- **Swing Point Markers**: Optional visual markers for swing highs and lows
- **Line Extension Options**: None, Right, or Both directions

#### Fibonacci Levels (Optional)
- **23.6% Level**: Early retracement level
- **38.2% Level**: Shallow retracement
- **50.0% Level**: Mid-point retracement (Entry level)
- **61.8% Level**: Deep retracement (Stop level)
- **78.6% Level**: Very deep retracement

#### Profit Targets
- **PT1 Extension**: Customizable first profit target (default 23.6%)
- **PT2 Extension**: Optional second profit target (default 61.8%)
- **Independent Controls**: Show/hide each profit target separately

### 3. **Visual Enhancements**
- **Color-coded levels**: Different colors for entry, stop, and profit target levels
- **Smart labeling**: Context-aware label positioning and styling
- **Line styles**: Dashed lines for retracements, solid lines for profit targets
- **Transparency control**: Semi-transparent colors for better chart readability
- **Swing markers**: Small triangular markers to identify swing points

### 4. **Information Dashboard**
- **Real-time statistics table**: Shows current indicator status
- **Swing count tracking**: Displays total number of detected swings
- **Parameter display**: Current settings at a glance
- **Market direction**: Shows last detected move direction (Bullish/Bearish)

### 5. **Smart Filtering**
- **Minimum swing size**: Filters out noise by requiring minimum percentage moves
- **Sequence validation**: Ensures proper swing sequence for valid setups
- **Quality control**: Only displays significant, tradeable moves

## How to Use

### Basic Setup
1. Add the indicator to your chart
2. Adjust the **Pivot Lookback Bars** based on your timeframe:
   - Lower timeframes (1m-15m): 3-5 bars
   - Medium timeframes (1H-4H): 5-10 bars
   - Higher timeframes (1D+): 10-20 bars

### Customization
1. **For Day Trading**: 
   - Enable 23.6% and 38.2% levels
   - Set minimum swing size to 0.1-0.5%
   - Show only 1-2 recent levels

2. **For Swing Trading**:
   - Focus on 50% and 61.8% levels
   - Set minimum swing size to 1-3%
   - Show 2-3 recent levels

3. **For Position Trading**:
   - Add 78.6% level
   - Set minimum swing size to 3-5%
   - Show multiple recent levels

### Trading Signals

#### Long Setup (Bullish)
- **Entry**: Price retraces to 50% level after an upward swing
- **Stop Loss**: Below 61.8% retracement level
- **Profit Target 1**: PT1 extension above the recent high
- **Profit Target 2**: PT2 extension for larger moves

#### Short Setup (Bearish)
- **Entry**: Price retraces to 50% level after a downward swing
- **Stop Loss**: Above 61.8% retracement level
- **Profit Target 1**: PT1 extension below the recent low
- **Profit Target 2**: PT2 extension for larger moves

## Advanced Features

### Alert Framework
- **Foundation for alerts**: Basic alert structure included
- **Customizable**: Can be expanded to alert on level touches
- **Level-specific**: Framework supports different alert types per level

### Multi-Timeframe Potential
- **Scalable design**: Code structure supports multi-timeframe analysis
- **Array-based**: Efficient for handling multiple timeframe data
- **Expandable**: Can be enhanced to show higher timeframe levels

## Best Practices

### Chart Setup
1. Use on clean charts without too many other indicators
2. Adjust colors to match your chart theme
3. Enable/disable levels based on your trading style
4. Use the information table to monitor indicator performance

### Risk Management
1. Always use stop losses at or beyond the 61.8% level
2. Consider partial profit-taking at PT1
3. Trail stops after PT1 is reached
4. Validate setups with additional confirmation indicators

### Timeframe Considerations
- **Lower timeframes**: More frequent but potentially noisier signals
- **Higher timeframes**: Fewer but typically more reliable signals
- **Multi-timeframe**: Use higher timeframe for bias, lower for entry

## Technical Notes

### Performance Optimizations
- Uses arrays instead of individual variables
- Limits object creation to prevent memory issues
- Implements smart cleanup of old data
- Efficient swing detection algorithm

### Code Structure
- Modular design with clear function separation
- Comprehensive input parameter organization
- Extensive commenting for maintainability
- Pine Script v5 best practices implementation

## Support & Customization

This indicator can be further customized for specific trading strategies:
- Add more Fibonacci levels
- Implement specific alert conditions
- Add multi-timeframe support
- Integrate with other technical indicators
- Create custom color schemes

The code is well-documented and structured to allow easy modifications while maintaining performance and reliability.